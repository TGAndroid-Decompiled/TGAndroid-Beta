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
public final class od1 extends oca {
    public static final rg6 m = new rg6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final nhd e;
    public final nd1 f;
    public final wld g;
    public final ppf h;
    public god i;
    public kd9 j;
    public CastDevice k;
    public a8e l;

    public od1(Context context, String str, String str2, nd1 nd1Var, wld wldVar, ppf ppfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = nd1Var;
        this.g = wldVar;
        this.h = ppfVar;
        dn5 f = f();
        zed zedVar = new zed(this);
        rg6 rg6Var = bgd.a;
        nhd nhdVar = null;
        if (f != null) {
            try {
                nhdVar = bgd.b(context).Z(nd1Var, f, zedVar);
            } catch (RemoteException | kj7 e) {
                bgd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", wgd.class.getSimpleName());
            }
        }
        this.e = nhdVar;
    }

    public static void g(od1 od1Var, int i) {
        ppf ppfVar = od1Var.h;
        if (ppfVar.q) {
            ppfVar.q = false;
            kd9 kd9Var = ppfVar.n;
            if (kd9Var != null) {
                hkf hkfVar = ppfVar.m;
                r0f.e("Must be called from the main thread.");
                if (hkfVar != null) {
                    kd9Var.i.remove(hkfVar);
                }
            }
            ppfVar.c.T(null);
            km2 km2Var = ppfVar.h;
            if (km2Var != null) {
                km2Var.J();
                km2Var.f = null;
            }
            km2 km2Var2 = ppfVar.i;
            if (km2Var2 != null) {
                km2Var2.J();
                km2Var2.f = null;
            }
            wz6 wz6Var = ppfVar.p;
            if (wz6Var != null) {
                wz6Var.l0(null, null);
                ppfVar.p.o0(new MediaMetadataCompat(new Bundle()));
                ppfVar.j(0, null);
            }
            wz6 wz6Var2 = ppfVar.p;
            if (wz6Var2 != null) {
                wz6Var2.j0(false);
                jz6 jz6Var = (jz6) ppfVar.p.b;
                MediaSession mediaSession = jz6Var.a;
                jz6Var.e.kill();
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
                jz6Var.b.a.set(null);
                mediaSession.release();
                ppfVar.p = null;
            }
            ppfVar.n = null;
            ppfVar.o = null;
            ppfVar.h();
            if (i == 0) {
                ppfVar.i();
            }
        }
        god godVar = od1Var.i;
        if (godVar != null) {
            tnb b = unb.b();
            b.a = sh5.e;
            b.d = (char) 8403;
            godVar.e(1, b.a());
            godVar.h();
            ea6 ea6Var = h44.I(godVar.g, godVar.l, "castDeviceControllerListenerKey").b;
            r0f.i(ea6Var, "Key must not be null");
            godVar.c(ea6Var, 8415);
            od1Var.i = null;
        }
        od1Var.k = null;
        kd9 kd9Var2 = od1Var.j;
        if (kd9Var2 != null) {
            kd9Var2.v(null);
            od1Var.j = null;
        }
    }

    public static void h(od1 od1Var, String str, Task task) {
        rg6 rg6Var = m;
        nhd nhdVar = od1Var.e;
        if (nhdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                oif oifVar = (oif) task.getResult();
                Status status = oifVar.a;
                if (status.b()) {
                    rg6Var.b("%s() -> success result", str);
                    kd9 kd9Var = new kd9(new gid());
                    od1Var.j = kd9Var;
                    kd9Var.v(od1Var.i);
                    od1Var.j.p(new hkf(od1Var, (byte) 0));
                    od1Var.j.u();
                    ppf ppfVar = od1Var.h;
                    kd9 kd9Var2 = od1Var.j;
                    r0f.e("Must be called from the main thread.");
                    ppfVar.a(kd9Var2, od1Var.k);
                    wr wrVar = oifVar.b;
                    r0f.h(wrVar);
                    String str2 = oifVar.c;
                    String str3 = oifVar.d;
                    r0f.h(str3);
                    boolean z = oifVar.e;
                    chd chdVar = (chd) nhdVar;
                    Parcel R = chdVar.R();
                    ppd.c(R, wrVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    chdVar.V(R, 4);
                    return;
                }
                rg6Var.b("%s() -> failure result", str);
                int i = status.a;
                chd chdVar2 = (chd) nhdVar;
                Parcel R2 = chdVar2.R();
                R2.writeInt(i);
                chdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof ao) {
                int statusCode = ((ao) exception).getStatusCode();
                chd chdVar3 = (chd) nhdVar;
                Parcel R3 = chdVar3.R();
                R3.writeInt(statusCode);
                chdVar3.V(R3, 5);
                return;
            }
            chd chdVar4 = (chd) nhdVar;
            Parcel R4 = chdVar4.R();
            R4.writeInt(2476);
            chdVar4.V(R4, 5);
        } catch (RemoteException e) {
            rg6Var.a(e, "Unable to call %s on %s.", "methods", nhd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od1.i(android.os.Bundle):void");
    }
}
