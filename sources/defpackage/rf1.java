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
public final class rf1 extends aqa {
    public static final jq6 m = new jq6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final myd e;
    public final qf1 f;
    public final s2e g;
    public final k6g h;
    public c5e i;
    public tp9 j;
    public CastDevice k;
    public zzb l;

    public rf1(Context context, String str, String str2, qf1 qf1Var, s2e s2eVar, k6g k6gVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = qf1Var;
        this.g = s2eVar;
        this.h = k6gVar;
        ew5 f = f();
        bwd bwdVar = new bwd(this);
        jq6 jq6Var = axd.a;
        myd mydVar = null;
        if (f != null) {
            try {
                mydVar = axd.b(context).Z(qf1Var, f, bwdVar);
            } catch (RemoteException | it7 e) {
                axd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", vxd.class.getSimpleName());
            }
        }
        this.e = mydVar;
    }

    public static void g(rf1 rf1Var, int i) {
        k6g k6gVar = rf1Var.h;
        if (k6gVar.q) {
            k6gVar.q = false;
            tp9 tp9Var = k6gVar.n;
            if (tp9Var != null) {
                c1g c1gVar = k6gVar.m;
                mif.e("Must be called from the main thread.");
                if (c1gVar != null) {
                    tp9Var.i.remove(c1gVar);
                }
            }
            k6gVar.c.T(null);
            pp2 pp2Var = k6gVar.h;
            if (pp2Var != null) {
                pp2Var.K();
                pp2Var.f = null;
            }
            pp2 pp2Var2 = k6gVar.i;
            if (pp2Var2 != null) {
                pp2Var2.K();
                pp2Var2.f = null;
            }
            p97 p97Var = k6gVar.p;
            if (p97Var != null) {
                p97Var.q0(null, null);
                k6gVar.p.t0(new MediaMetadataCompat(new Bundle()));
                k6gVar.j(0, null);
            }
            p97 p97Var2 = k6gVar.p;
            if (p97Var2 != null) {
                p97Var2.o0(false);
                c97 c97Var = (c97) k6gVar.p.b;
                MediaSession mediaSession = c97Var.a;
                c97Var.e.kill();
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
                c97Var.b.a.set(null);
                mediaSession.release();
                k6gVar.p = null;
            }
            k6gVar.n = null;
            k6gVar.o = null;
            k6gVar.h();
            if (i == 0) {
                k6gVar.i();
            }
        }
        c5e c5eVar = rf1Var.i;
        if (c5eVar != null) {
            e2c b = f2c.b();
            b.a = ewe.d;
            b.d = (char) 8403;
            c5eVar.e(1, b.a());
            c5eVar.h();
            vj6 vj6Var = kn4.o(c5eVar.g, c5eVar.l, "castDeviceControllerListenerKey").b;
            mif.i(vj6Var, "Key must not be null");
            c5eVar.c(vj6Var, 8415);
            rf1Var.i = null;
        }
        rf1Var.k = null;
        tp9 tp9Var2 = rf1Var.j;
        if (tp9Var2 != null) {
            tp9Var2.v(null);
            rf1Var.j = null;
        }
    }

    public static void h(rf1 rf1Var, String str, Task task) {
        jq6 jq6Var = m;
        myd mydVar = rf1Var.e;
        if (mydVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                izf izfVar = (izf) task.getResult();
                Status status = izfVar.a;
                if (status.b()) {
                    jq6Var.b("%s() -> success result", str);
                    tp9 tp9Var = new tp9(new ezd());
                    rf1Var.j = tp9Var;
                    tp9Var.v(rf1Var.i);
                    rf1Var.j.p(new c1g(rf1Var, (byte) 0));
                    rf1Var.j.u();
                    k6g k6gVar = rf1Var.h;
                    tp9 tp9Var2 = rf1Var.j;
                    mif.e("Must be called from the main thread.");
                    k6gVar.a(tp9Var2, rf1Var.k);
                    ws wsVar = izfVar.b;
                    mif.h(wsVar);
                    String str2 = izfVar.c;
                    String str3 = izfVar.d;
                    mif.h(str3);
                    boolean z = izfVar.e;
                    byd bydVar = (byd) mydVar;
                    Parcel R = bydVar.R();
                    l6e.c(R, wsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    bydVar.V(R, 4);
                    return;
                }
                jq6Var.b("%s() -> failure result", str);
                int i = status.a;
                byd bydVar2 = (byd) mydVar;
                Parcel R2 = bydVar2.R();
                R2.writeInt(i);
                bydVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof cp) {
                int statusCode = ((cp) exception).getStatusCode();
                byd bydVar3 = (byd) mydVar;
                Parcel R3 = bydVar3.R();
                R3.writeInt(statusCode);
                bydVar3.V(R3, 5);
                return;
            }
            byd bydVar4 = (byd) mydVar;
            Parcel R4 = bydVar4.R();
            R4.writeInt(2476);
            bydVar4.V(R4, 5);
        } catch (RemoteException e) {
            jq6Var.a(e, "Unable to call %s on %s.", "methods", myd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf1.i(android.os.Bundle):void");
    }
}
