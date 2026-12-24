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
public final class rg1 extends rra {
    public static final sr6 m = new sr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final a1e e;
    public final qg1 f;
    public final h5e g;
    public final w8g h;
    public r7e i;
    public lr9 j;
    public CastDevice k;
    public jxd l;

    public rg1(Context context, String str, String str2, qg1 qg1Var, h5e h5eVar, w8g w8gVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = qg1Var;
        this.g = h5eVar;
        this.h = w8gVar;
        lx5 f = f();
        pyd pydVar = new pyd(this);
        sr6 sr6Var = ozd.a;
        a1e a1eVar = null;
        if (f != null) {
            try {
                a1eVar = ozd.b(context).Z(qg1Var, f, pydVar);
            } catch (RemoteException | uu7 e) {
                ozd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", j0e.class.getSimpleName());
            }
        }
        this.e = a1eVar;
    }

    public static void g(rg1 rg1Var, int i) {
        w8g w8gVar = rg1Var.h;
        if (w8gVar.q) {
            w8gVar.q = false;
            lr9 lr9Var = w8gVar.n;
            if (lr9Var != null) {
                o3g o3gVar = w8gVar.m;
                zkf.e("Must be called from the main thread.");
                if (o3gVar != null) {
                    lr9Var.i.remove(o3gVar);
                }
            }
            w8gVar.c.T(null);
            rq2 rq2Var = w8gVar.h;
            if (rq2Var != null) {
                rq2Var.K();
                rq2Var.f = null;
            }
            rq2 rq2Var2 = w8gVar.i;
            if (rq2Var2 != null) {
                rq2Var2.K();
                rq2Var2.f = null;
            }
            bb7 bb7Var = w8gVar.p;
            if (bb7Var != null) {
                bb7Var.s0(null, null);
                w8gVar.p.u0(new MediaMetadataCompat(new Bundle()));
                w8gVar.j(0, null);
            }
            bb7 bb7Var2 = w8gVar.p;
            if (bb7Var2 != null) {
                bb7Var2.q0(false);
                oa7 oa7Var = (oa7) w8gVar.p.b;
                MediaSession mediaSession = oa7Var.a;
                oa7Var.e.kill();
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
                oa7Var.b.a.set(null);
                mediaSession.release();
                w8gVar.p = null;
            }
            w8gVar.n = null;
            w8gVar.o = null;
            w8gVar.h();
            if (i == 0) {
                w8gVar.i();
            }
        }
        r7e r7eVar = rg1Var.i;
        if (r7eVar != null) {
            f4c b = g4c.b();
            b.a = sye.d;
            b.d = (char) 8403;
            r7eVar.e(1, b.a());
            r7eVar.h();
            el6 el6Var = oo4.m(r7eVar.g, r7eVar.l, "castDeviceControllerListenerKey").b;
            zkf.i(el6Var, "Key must not be null");
            r7eVar.c(el6Var, 8415);
            rg1Var.i = null;
        }
        rg1Var.k = null;
        lr9 lr9Var2 = rg1Var.j;
        if (lr9Var2 != null) {
            lr9Var2.v(null);
            rg1Var.j = null;
        }
    }

    public static void h(rg1 rg1Var, String str, Task task) {
        sr6 sr6Var = m;
        a1e a1eVar = rg1Var.e;
        if (a1eVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                v1g v1gVar = (v1g) task.getResult();
                Status status = v1gVar.a;
                if (status.b()) {
                    sr6Var.b("%s() -> success result", str);
                    lr9 lr9Var = new lr9(new s1e());
                    rg1Var.j = lr9Var;
                    lr9Var.v(rg1Var.i);
                    rg1Var.j.p(new o3g(rg1Var, (byte) 0));
                    rg1Var.j.u();
                    w8g w8gVar = rg1Var.h;
                    lr9 lr9Var2 = rg1Var.j;
                    zkf.e("Must be called from the main thread.");
                    w8gVar.a(lr9Var2, rg1Var.k);
                    xt xtVar = v1gVar.b;
                    zkf.h(xtVar);
                    String str2 = v1gVar.c;
                    String str3 = v1gVar.d;
                    zkf.h(str3);
                    boolean z = v1gVar.e;
                    p0e p0eVar = (p0e) a1eVar;
                    Parcel R = p0eVar.R();
                    a9e.c(R, xtVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    p0eVar.V(R, 4);
                    return;
                }
                sr6Var.b("%s() -> failure result", str);
                int i = status.a;
                p0e p0eVar2 = (p0e) a1eVar;
                Parcel R2 = p0eVar2.R();
                R2.writeInt(i);
                p0eVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof cq) {
                int statusCode = ((cq) exception).getStatusCode();
                p0e p0eVar3 = (p0e) a1eVar;
                Parcel R3 = p0eVar3.R();
                R3.writeInt(statusCode);
                p0eVar3.V(R3, 5);
                return;
            }
            p0e p0eVar4 = (p0e) a1eVar;
            Parcel R4 = p0eVar4.R();
            R4.writeInt(2476);
            p0eVar4.V(R4, 5);
        } catch (RemoteException e) {
            sr6Var.a(e, "Unable to call %s on %s.", "methods", a1e.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg1.i(android.os.Bundle):void");
    }
}
