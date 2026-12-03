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
public final class me1 extends hea {
    public static final ii6 m = new ii6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final pjd e;
    public final le1 f;
    public final aod g;
    public final rrf h;
    public kqd i;
    public ef9 j;
    public CastDevice k;
    public mhe l;

    public me1(Context context, String str, String str2, le1 le1Var, aod aodVar, rrf rrfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = le1Var;
        this.g = aodVar;
        this.h = rrfVar;
        uo5 f = f();
        bhd bhdVar = new bhd(this);
        ii6 ii6Var = did.a;
        pjd pjdVar = null;
        if (f != null) {
            try {
                pjdVar = did.b(context).Z(le1Var, f, bhdVar);
            } catch (RemoteException | dl7 e) {
                did.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", yid.class.getSimpleName());
            }
        }
        this.e = pjdVar;
    }

    public static void g(me1 me1Var, int i) {
        rrf rrfVar = me1Var.h;
        if (rrfVar.q) {
            rrfVar.q = false;
            ef9 ef9Var = rrfVar.n;
            if (ef9Var != null) {
                jmf jmfVar = rrfVar.m;
                u2f.e("Must be called from the main thread.");
                if (jmfVar != null) {
                    ef9Var.i.remove(jmfVar);
                }
            }
            rrfVar.c.T(null);
            rn2 rn2Var = rrfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = rrfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            n17 n17Var = rrfVar.p;
            if (n17Var != null) {
                n17Var.q0(null, null);
                rrfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                rrfVar.j(0, null);
            }
            n17 n17Var2 = rrfVar.p;
            if (n17Var2 != null) {
                n17Var2.n0(false);
                a17 a17Var = (a17) rrfVar.p.b;
                MediaSession mediaSession = a17Var.a;
                a17Var.e.kill();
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
                a17Var.b.a.set(null);
                mediaSession.release();
                rrfVar.p = null;
            }
            rrfVar.n = null;
            rrfVar.o = null;
            rrfVar.h();
            if (i == 0) {
                rrfVar.i();
            }
        }
        kqd kqdVar = me1Var.i;
        if (kqdVar != null) {
            spb b = tpb.b();
            b.a = jj5.e;
            b.d = (char) 8403;
            kqdVar.e(1, b.a());
            kqdVar.h();
            vb6 vb6Var = zo3.C(kqdVar.g, kqdVar.l, "castDeviceControllerListenerKey").b;
            u2f.i(vb6Var, "Key must not be null");
            kqdVar.c(vb6Var, 8415);
            me1Var.i = null;
        }
        me1Var.k = null;
        ef9 ef9Var2 = me1Var.j;
        if (ef9Var2 != null) {
            ef9Var2.v(null);
            me1Var.j = null;
        }
    }

    public static void h(me1 me1Var, String str, Task task) {
        ii6 ii6Var = m;
        pjd pjdVar = me1Var.e;
        if (pjdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                qkf qkfVar = (qkf) task.getResult();
                Status status = qkfVar.a;
                if (status.b()) {
                    ii6Var.b("%s() -> success result", str);
                    ef9 ef9Var = new ef9(new jkd());
                    me1Var.j = ef9Var;
                    ef9Var.v(me1Var.i);
                    me1Var.j.p(new jmf(me1Var, (byte) 0));
                    me1Var.j.u();
                    rrf rrfVar = me1Var.h;
                    ef9 ef9Var2 = me1Var.j;
                    u2f.e("Must be called from the main thread.");
                    rrfVar.a(ef9Var2, me1Var.k);
                    is isVar = qkfVar.b;
                    u2f.h(isVar);
                    String str2 = qkfVar.c;
                    String str3 = qkfVar.d;
                    u2f.h(str3);
                    boolean z = qkfVar.e;
                    ejd ejdVar = (ejd) pjdVar;
                    Parcel R = ejdVar.R();
                    srd.c(R, isVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    ejdVar.V(R, 4);
                    return;
                }
                ii6Var.b("%s() -> failure result", str);
                int i = status.a;
                ejd ejdVar2 = (ejd) pjdVar;
                Parcel R2 = ejdVar2.R();
                R2.writeInt(i);
                ejdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof no) {
                int statusCode = ((no) exception).getStatusCode();
                ejd ejdVar3 = (ejd) pjdVar;
                Parcel R3 = ejdVar3.R();
                R3.writeInt(statusCode);
                ejdVar3.V(R3, 5);
                return;
            }
            ejd ejdVar4 = (ejd) pjdVar;
            Parcel R4 = ejdVar4.R();
            R4.writeInt(2476);
            ejdVar4.V(R4, 5);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "methods", pjd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me1.i(android.os.Bundle):void");
    }
}
