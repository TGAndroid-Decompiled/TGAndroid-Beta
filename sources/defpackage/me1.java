package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Field;
import java.util.HashSet;
public final class me1 extends iea {
    public static final ji6 m = new ji6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final qjd e;
    public final le1 f;
    public final bod g;
    public final srf h;
    public lqd i;
    public ff9 j;
    public CastDevice k;
    public nhe l;

    public me1(Context context, String str, String str2, le1 le1Var, bod bodVar, srf srfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = le1Var;
        this.g = bodVar;
        this.h = srfVar;
        vo5 f = f();
        chd chdVar = new chd(this);
        ji6 ji6Var = eid.a;
        qjd qjdVar = null;
        if (f != null) {
            try {
                qjdVar = eid.b(context).Z(le1Var, f, chdVar);
            } catch (RemoteException | el7 e) {
                eid.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", zid.class.getSimpleName());
            }
        }
        this.e = qjdVar;
    }

    public static void g(me1 me1Var, int i) {
        srf srfVar = me1Var.h;
        if (srfVar.q) {
            srfVar.q = false;
            ff9 ff9Var = srfVar.n;
            if (ff9Var != null) {
                kmf kmfVar = srfVar.m;
                v2f.e("Must be called from the main thread.");
                if (kmfVar != null) {
                    ff9Var.i.remove(kmfVar);
                }
            }
            srfVar.c.T(null);
            rn2 rn2Var = srfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = srfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            o17 o17Var = srfVar.p;
            if (o17Var != null) {
                o17Var.q0(null, null);
                srfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                srfVar.j(0, null);
            }
            o17 o17Var2 = srfVar.p;
            if (o17Var2 != null) {
                o17Var2.n0(false);
                b17 b17Var = (b17) srfVar.p.b;
                MediaSession mediaSession = b17Var.a;
                b17Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
                    }
                }
                mediaSession.setCallback(null);
                b17Var.b.a.set(null);
                mediaSession.release();
                srfVar.p = null;
            }
            srfVar.n = null;
            srfVar.o = null;
            srfVar.h();
            if (i == 0) {
                srfVar.i();
            }
        }
        lqd lqdVar = me1Var.i;
        if (lqdVar != null) {
            tpb b = upb.b();
            b.a = kj5.e;
            b.d = (char) 8403;
            lqdVar.e(1, b.a());
            lqdVar.h();
            wb6 wb6Var = zo3.C(lqdVar.g, lqdVar.l, "castDeviceControllerListenerKey").b;
            v2f.i(wb6Var, "Key must not be null");
            lqdVar.c(wb6Var, 8415);
            me1Var.i = null;
        }
        me1Var.k = null;
        ff9 ff9Var2 = me1Var.j;
        if (ff9Var2 != null) {
            ff9Var2.v(null);
            me1Var.j = null;
        }
    }

    public static void h(me1 me1Var, String str, Task task) {
        ji6 ji6Var = m;
        qjd qjdVar = me1Var.e;
        if (qjdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                rkf rkfVar = (rkf) task.getResult();
                Status status = rkfVar.a;
                if (status.b()) {
                    ji6Var.b("%s() -> success result", str);
                    ff9 ff9Var = new ff9(new kkd());
                    me1Var.j = ff9Var;
                    ff9Var.v(me1Var.i);
                    me1Var.j.p(new kmf(me1Var, (byte) 0));
                    me1Var.j.u();
                    srf srfVar = me1Var.h;
                    ff9 ff9Var2 = me1Var.j;
                    v2f.e("Must be called from the main thread.");
                    srfVar.a(ff9Var2, me1Var.k);
                    is isVar = rkfVar.b;
                    v2f.h(isVar);
                    String str2 = rkfVar.c;
                    String str3 = rkfVar.d;
                    v2f.h(str3);
                    boolean z = rkfVar.e;
                    fjd fjdVar = (fjd) qjdVar;
                    Parcel R = fjdVar.R();
                    trd.c(R, isVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    fjdVar.V(R, 4);
                    return;
                }
                ji6Var.b("%s() -> failure result", str);
                int i = status.a;
                fjd fjdVar2 = (fjd) qjdVar;
                Parcel R2 = fjdVar2.R();
                R2.writeInt(i);
                fjdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof no) {
                int statusCode = ((no) exception).getStatusCode();
                fjd fjdVar3 = (fjd) qjdVar;
                Parcel R3 = fjdVar3.R();
                R3.writeInt(statusCode);
                fjdVar3.V(R3, 5);
                return;
            }
            fjd fjdVar4 = (fjd) qjdVar;
            Parcel R4 = fjdVar4.R();
            R4.writeInt(2476);
            fjdVar4.V(R4, 5);
        } catch (RemoteException e) {
            ji6Var.a(e, "Unable to call %s on %s.", "methods", qjd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me1.i(android.os.Bundle):void");
    }
}
