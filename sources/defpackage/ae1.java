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
public final class ae1 extends sda {
    public static final ph6 m = new ph6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final qid e;
    public final zd1 f;
    public final and g;
    public final rqf h;
    public kpd i;
    public oe9 j;
    public CastDevice k;
    public nsd l;

    public ae1(Context context, String str, String str2, zd1 zd1Var, and andVar, rqf rqfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = zd1Var;
        this.g = andVar;
        this.h = rqfVar;
        bo5 f = f();
        cgd cgdVar = new cgd(this);
        ph6 ph6Var = ehd.a;
        qid qidVar = null;
        if (f != null) {
            try {
                qidVar = ehd.b(context).Z(zd1Var, f, cgdVar);
            } catch (RemoteException | lk7 e) {
                ehd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", zhd.class.getSimpleName());
            }
        }
        this.e = qidVar;
    }

    public static void g(ae1 ae1Var, int i) {
        rqf rqfVar = ae1Var.h;
        if (rqfVar.q) {
            rqfVar.q = false;
            oe9 oe9Var = rqfVar.n;
            if (oe9Var != null) {
                jlf jlfVar = rqfVar.m;
                w1f.e("Must be called from the main thread.");
                if (jlfVar != null) {
                    oe9Var.i.remove(jlfVar);
                }
            }
            rqfVar.c.T(null);
            dn2 dn2Var = rqfVar.h;
            if (dn2Var != null) {
                dn2Var.K();
                dn2Var.f = null;
            }
            dn2 dn2Var2 = rqfVar.i;
            if (dn2Var2 != null) {
                dn2Var2.K();
                dn2Var2.f = null;
            }
            v07 v07Var = rqfVar.p;
            if (v07Var != null) {
                v07Var.p0(null, null);
                rqfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                rqfVar.j(0, null);
            }
            v07 v07Var2 = rqfVar.p;
            if (v07Var2 != null) {
                v07Var2.m0(false);
                i07 i07Var = (i07) rqfVar.p.b;
                MediaSession mediaSession = i07Var.a;
                i07Var.e.kill();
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
                i07Var.b.a.set(null);
                mediaSession.release();
                rqfVar.p = null;
            }
            rqfVar.n = null;
            rqfVar.o = null;
            rqfVar.h();
            if (i == 0) {
                rqfVar.i();
            }
        }
        kpd kpdVar = ae1Var.i;
        if (kpdVar != null) {
            zob b = apb.b();
            b.a = qi5.e;
            b.d = (char) 8403;
            kpdVar.e(1, b.a());
            kpdVar.h();
            cb6 cb6Var = fo3.z(kpdVar.g, kpdVar.l, "castDeviceControllerListenerKey").b;
            w1f.i(cb6Var, "Key must not be null");
            kpdVar.c(cb6Var, 8415);
            ae1Var.i = null;
        }
        ae1Var.k = null;
        oe9 oe9Var2 = ae1Var.j;
        if (oe9Var2 != null) {
            oe9Var2.v(null);
            ae1Var.j = null;
        }
    }

    public static void h(ae1 ae1Var, String str, Task task) {
        ph6 ph6Var = m;
        qid qidVar = ae1Var.e;
        if (qidVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                qjf qjfVar = (qjf) task.getResult();
                Status status = qjfVar.a;
                if (status.b()) {
                    ph6Var.b("%s() -> success result", str);
                    oe9 oe9Var = new oe9(new jjd());
                    ae1Var.j = oe9Var;
                    oe9Var.v(ae1Var.i);
                    ae1Var.j.p(new jlf(ae1Var, (byte) 0));
                    ae1Var.j.u();
                    rqf rqfVar = ae1Var.h;
                    oe9 oe9Var2 = ae1Var.j;
                    w1f.e("Must be called from the main thread.");
                    rqfVar.a(oe9Var2, ae1Var.k);
                    vr vrVar = qjfVar.b;
                    w1f.h(vrVar);
                    String str2 = qjfVar.c;
                    String str3 = qjfVar.d;
                    w1f.h(str3);
                    boolean z = qjfVar.e;
                    fid fidVar = (fid) qidVar;
                    Parcel R = fidVar.R();
                    sqd.c(R, vrVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    fidVar.V(R, 4);
                    return;
                }
                ph6Var.b("%s() -> failure result", str);
                int i = status.a;
                fid fidVar2 = (fid) qidVar;
                Parcel R2 = fidVar2.R();
                R2.writeInt(i);
                fidVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof zn) {
                int statusCode = ((zn) exception).getStatusCode();
                fid fidVar3 = (fid) qidVar;
                Parcel R3 = fidVar3.R();
                R3.writeInt(statusCode);
                fidVar3.V(R3, 5);
                return;
            }
            fid fidVar4 = (fid) qidVar;
            Parcel R4 = fidVar4.R();
            R4.writeInt(2476);
            fidVar4.V(R4, 5);
        } catch (RemoteException e) {
            ph6Var.a(e, "Unable to call %s on %s.", "methods", qid.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae1.i(android.os.Bundle):void");
    }
}
