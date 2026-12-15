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
public final class af1 extends xha {
    public static final zk6 m = new zk6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final pnd e;
    public final ze1 f;
    public final yrd g;
    public final qvf h;
    public iud i;
    public ri9 j;
    public CastDevice k;
    public rid l;

    public af1(Context context, String str, String str2, ze1 ze1Var, yrd yrdVar, qvf qvfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ze1Var;
        this.g = yrdVar;
        this.h = qvfVar;
        hr5 f = f();
        bld bldVar = new bld(this);
        zk6 zk6Var = dmd.a;
        pnd pndVar = null;
        if (f != null) {
            try {
                pndVar = dmd.b(context).Z(ze1Var, f, bldVar);
            } catch (RemoteException | ln7 e) {
                dmd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", ymd.class.getSimpleName());
            }
        }
        this.e = pndVar;
    }

    public static void g(af1 af1Var, int i) {
        qvf qvfVar = af1Var.h;
        if (qvfVar.q) {
            qvfVar.q = false;
            ri9 ri9Var = qvfVar.n;
            if (ri9Var != null) {
                iqf iqfVar = qvfVar.m;
                z6f.e("Must be called from the main thread.");
                if (iqfVar != null) {
                    ri9Var.i.remove(iqfVar);
                }
            }
            qvfVar.c.T(null);
            mo2 mo2Var = qvfVar.h;
            if (mo2Var != null) {
                mo2Var.K();
                mo2Var.f = null;
            }
            mo2 mo2Var2 = qvfVar.i;
            if (mo2Var2 != null) {
                mo2Var2.K();
                mo2Var2.f = null;
            }
            s37 s37Var = qvfVar.p;
            if (s37Var != null) {
                s37Var.l0(null, null);
                qvfVar.p.n0(new MediaMetadataCompat(new Bundle()));
                qvfVar.j(0, null);
            }
            s37 s37Var2 = qvfVar.p;
            if (s37Var2 != null) {
                s37Var2.j0(false);
                f37 f37Var = (f37) qvfVar.p.b;
                MediaSession mediaSession = f37Var.a;
                f37Var.e.kill();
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
                f37Var.b.a.set(null);
                mediaSession.release();
                qvfVar.p = null;
            }
            qvfVar.n = null;
            qvfVar.o = null;
            qvfVar.h();
            if (i == 0) {
                qvfVar.i();
            }
        }
        iud iudVar = af1Var.i;
        if (iudVar != null) {
            qtb b = rtb.b();
            b.a = xl5.e;
            b.d = (char) 8403;
            iudVar.e(1, b.a());
            iudVar.h();
            me6 me6Var = t64.j0(iudVar.g, iudVar.l, "castDeviceControllerListenerKey").b;
            z6f.i(me6Var, "Key must not be null");
            iudVar.c(me6Var, 8415);
            af1Var.i = null;
        }
        af1Var.k = null;
        ri9 ri9Var2 = af1Var.j;
        if (ri9Var2 != null) {
            ri9Var2.v(null);
            af1Var.j = null;
        }
    }

    public static void h(af1 af1Var, String str, Task task) {
        zk6 zk6Var = m;
        pnd pndVar = af1Var.e;
        if (pndVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                oof oofVar = (oof) task.getResult();
                Status status = oofVar.a;
                if (status.b()) {
                    zk6Var.b("%s() -> success result", str);
                    ri9 ri9Var = new ri9(new iod());
                    af1Var.j = ri9Var;
                    ri9Var.v(af1Var.i);
                    af1Var.j.p(new iqf(af1Var, (byte) 0));
                    af1Var.j.u();
                    qvf qvfVar = af1Var.h;
                    ri9 ri9Var2 = af1Var.j;
                    z6f.e("Must be called from the main thread.");
                    qvfVar.a(ri9Var2, af1Var.k);
                    vs vsVar = oofVar.b;
                    z6f.h(vsVar);
                    String str2 = oofVar.c;
                    String str3 = oofVar.d;
                    z6f.h(str3);
                    boolean z = oofVar.e;
                    end endVar = (end) pndVar;
                    Parcel R = endVar.R();
                    qvd.c(R, vsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    endVar.V(R, 4);
                    return;
                }
                zk6Var.b("%s() -> failure result", str);
                int i = status.a;
                end endVar2 = (end) pndVar;
                Parcel R2 = endVar2.R();
                R2.writeInt(i);
                endVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof bp) {
                int statusCode = ((bp) exception).getStatusCode();
                end endVar3 = (end) pndVar;
                Parcel R3 = endVar3.R();
                R3.writeInt(statusCode);
                endVar3.V(R3, 5);
                return;
            }
            end endVar4 = (end) pndVar;
            Parcel R4 = endVar4.R();
            R4.writeInt(2476);
            endVar4.V(R4, 5);
        } catch (RemoteException e) {
            zk6Var.a(e, "Unable to call %s on %s.", "methods", pnd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af1.i(android.os.Bundle):void");
    }
}
