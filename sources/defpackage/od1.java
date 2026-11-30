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
public final class od1 extends iba {
    public static final mf6 m = new mf6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final vfd e;
    public final nd1 f;
    public final ekd g;
    public final xnf h;
    public omd i;
    public dc9 j;
    public CastDevice k;
    public rde l;

    public od1(Context context, String str, String str2, nd1 nd1Var, ekd ekdVar, xnf xnfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = nd1Var;
        this.g = ekdVar;
        this.h = xnfVar;
        zl5 f = f();
        hdd hddVar = new hdd(this);
        mf6 mf6Var = jed.a;
        vfd vfdVar = null;
        if (f != null) {
            try {
                vfdVar = jed.b(context).Z(nd1Var, f, hddVar);
            } catch (RemoteException | hi7 e) {
                jed.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", efd.class.getSimpleName());
            }
        }
        this.e = vfdVar;
    }

    public static void g(od1 od1Var, int i) {
        xnf xnfVar = od1Var.h;
        if (xnfVar.q) {
            xnfVar.q = false;
            dc9 dc9Var = xnfVar.n;
            if (dc9Var != null) {
                pif pifVar = xnfVar.m;
                vye.e("Must be called from the main thread.");
                if (pifVar != null) {
                    dc9Var.i.remove(pifVar);
                }
            }
            xnfVar.c.T(null);
            jm2 jm2Var = xnfVar.h;
            if (jm2Var != null) {
                jm2Var.J();
                jm2Var.f = null;
            }
            jm2 jm2Var2 = xnfVar.i;
            if (jm2Var2 != null) {
                jm2Var2.J();
                jm2Var2.f = null;
            }
            vy6 vy6Var = xnfVar.p;
            if (vy6Var != null) {
                vy6Var.p0(null, null);
                xnfVar.p.r0(new MediaMetadataCompat(new Bundle()));
                xnfVar.j(0, null);
            }
            vy6 vy6Var2 = xnfVar.p;
            if (vy6Var2 != null) {
                vy6Var2.n0(false);
                iy6 iy6Var = (iy6) xnfVar.p.b;
                MediaSession mediaSession = iy6Var.a;
                iy6Var.e.kill();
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
                iy6Var.b.a.set(null);
                mediaSession.release();
                xnfVar.p = null;
            }
            xnfVar.n = null;
            xnfVar.o = null;
            xnfVar.h();
            if (i == 0) {
                xnfVar.i();
            }
        }
        omd omdVar = od1Var.i;
        if (omdVar != null) {
            lmb b = mmb.b();
            b.a = og5.e;
            b.d = (char) 8403;
            omdVar.e(1, b.a());
            omdVar.h();
            b96 b96Var = jj3.T(omdVar.g, omdVar.l, "castDeviceControllerListenerKey").b;
            vye.i(b96Var, "Key must not be null");
            omdVar.c(b96Var, 8415);
            od1Var.i = null;
        }
        od1Var.k = null;
        dc9 dc9Var2 = od1Var.j;
        if (dc9Var2 != null) {
            dc9Var2.v(null);
            od1Var.j = null;
        }
    }

    public static void h(od1 od1Var, String str, Task task) {
        mf6 mf6Var = m;
        vfd vfdVar = od1Var.e;
        if (vfdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                wgf wgfVar = (wgf) task.getResult();
                Status status = wgfVar.a;
                if (status.b()) {
                    mf6Var.b("%s() -> success result", str);
                    dc9 dc9Var = new dc9(new ogd());
                    od1Var.j = dc9Var;
                    dc9Var.v(od1Var.i);
                    od1Var.j.p(new pif(od1Var, (byte) 0));
                    od1Var.j.u();
                    xnf xnfVar = od1Var.h;
                    dc9 dc9Var2 = od1Var.j;
                    vye.e("Must be called from the main thread.");
                    xnfVar.a(dc9Var2, od1Var.k);
                    wr wrVar = wgfVar.b;
                    vye.h(wrVar);
                    String str2 = wgfVar.c;
                    String str3 = wgfVar.d;
                    vye.h(str3);
                    boolean z = wgfVar.e;
                    kfd kfdVar = (kfd) vfdVar;
                    Parcel R = kfdVar.R();
                    xnd.c(R, wrVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    kfdVar.V(R, 4);
                    return;
                }
                mf6Var.b("%s() -> failure result", str);
                int i = status.a;
                kfd kfdVar2 = (kfd) vfdVar;
                Parcel R2 = kfdVar2.R();
                R2.writeInt(i);
                kfdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof zn) {
                int statusCode = ((zn) exception).getStatusCode();
                kfd kfdVar3 = (kfd) vfdVar;
                Parcel R3 = kfdVar3.R();
                R3.writeInt(statusCode);
                kfdVar3.V(R3, 5);
                return;
            }
            kfd kfdVar4 = (kfd) vfdVar;
            Parcel R4 = kfdVar4.R();
            R4.writeInt(2476);
            kfdVar4.V(R4, 5);
        } catch (RemoteException e) {
            mf6Var.a(e, "Unable to call %s on %s.", "methods", vfd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od1.i(android.os.Bundle):void");
    }
}
