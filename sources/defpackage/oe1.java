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
public final class oe1 extends tca {
    public static final ii6 m = new ii6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final xlg e;
    public final ne1 f;
    public final eqg g;
    public final pti h;
    public psg i;
    public ie9 j;
    public CastDevice k;
    public ina l;

    public oe1(Context context, String str, String str2, ne1 ne1Var, eqg eqgVar, pti ptiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ne1Var;
        this.g = eqgVar;
        this.h = ptiVar;
        jo5 f = f();
        mjg mjgVar = new mjg(this);
        ii6 ii6Var = lkg.a;
        xlg xlgVar = null;
        if (f != null) {
            try {
                xlgVar = lkg.b(context).Z(ne1Var, f, mjgVar);
            } catch (RemoteException | mk7 e) {
                lkg.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", glg.class.getSimpleName());
            }
        }
        this.e = xlgVar;
    }

    public static void g(oe1 oe1Var, int i) {
        pti ptiVar = oe1Var.h;
        if (ptiVar.q) {
            ptiVar.q = false;
            ie9 ie9Var = ptiVar.n;
            if (ie9Var != null) {
                hoi hoiVar = ptiVar.m;
                z6i.e("Must be called from the main thread.");
                if (hoiVar != null) {
                    ie9Var.i.remove(hoiVar);
                }
            }
            ptiVar.c.T(null);
            hm2 hm2Var = ptiVar.h;
            if (hm2Var != null) {
                hm2Var.P();
                hm2Var.f = null;
            }
            hm2 hm2Var2 = ptiVar.i;
            if (hm2Var2 != null) {
                hm2Var2.P();
                hm2Var2.f = null;
            }
            f17 f17Var = ptiVar.p;
            if (f17Var != null) {
                f17Var.m0(null, null);
                ptiVar.p.q0(new MediaMetadataCompat(new Bundle()));
                ptiVar.j(0, null);
            }
            f17 f17Var2 = ptiVar.p;
            if (f17Var2 != null) {
                f17Var2.k0(false);
                s07 s07Var = (s07) ptiVar.p.b;
                MediaSession mediaSession = s07Var.a;
                s07Var.e.kill();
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
                s07Var.b.a.set(null);
                mediaSession.release();
                ptiVar.p = null;
            }
            ptiVar.n = null;
            ptiVar.o = null;
            ptiVar.h();
            if (i == 0) {
                ptiVar.i();
            }
        }
        psg psgVar = oe1Var.i;
        if (psgVar != null) {
            wqe b = xqe.b();
            b.a = ojh.e;
            b.d = (char) 8403;
            psgVar.e(1, b.a());
            psgVar.h();
            jb6 jb6Var = bn3.j(psgVar.g, psgVar.l, "castDeviceControllerListenerKey").b;
            z6i.i(jb6Var, "Key must not be null");
            psgVar.c(jb6Var, 8415);
            oe1Var.i = null;
        }
        oe1Var.k = null;
        ie9 ie9Var2 = oe1Var.j;
        if (ie9Var2 != null) {
            ie9Var2.v(null);
            oe1Var.j = null;
        }
    }

    public static void h(oe1 oe1Var, String str, Task task) {
        ii6 ii6Var = m;
        xlg xlgVar = oe1Var.e;
        if (xlgVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                omi omiVar = (omi) task.getResult();
                Status status = omiVar.a;
                if (status.b()) {
                    ii6Var.b("%s() -> success result", str);
                    ie9 ie9Var = new ie9(new qmg());
                    oe1Var.j = ie9Var;
                    ie9Var.v(oe1Var.i);
                    oe1Var.j.p(new hoi(oe1Var, (byte) 0));
                    oe1Var.j.u();
                    pti ptiVar = oe1Var.h;
                    ie9 ie9Var2 = oe1Var.j;
                    z6i.e("Must be called from the main thread.");
                    ptiVar.a(ie9Var2, oe1Var.k);
                    kt ktVar = omiVar.b;
                    z6i.h(ktVar);
                    String str2 = omiVar.c;
                    String str3 = omiVar.d;
                    z6i.h(str3);
                    boolean z = omiVar.e;
                    mlg mlgVar = (mlg) xlgVar;
                    Parcel R = mlgVar.R();
                    ytg.c(R, ktVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    mlgVar.V(R, 4);
                    return;
                }
                ii6Var.b("%s() -> failure result", str);
                int i = status.a;
                mlg mlgVar2 = (mlg) xlgVar;
                Parcel R2 = mlgVar2.R();
                R2.writeInt(i);
                mlgVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof pp) {
                int statusCode = ((pp) exception).getStatusCode();
                mlg mlgVar3 = (mlg) xlgVar;
                Parcel R3 = mlgVar3.R();
                R3.writeInt(statusCode);
                mlgVar3.V(R3, 5);
                return;
            }
            mlg mlgVar4 = (mlg) xlgVar;
            Parcel R4 = mlgVar4.R();
            R4.writeInt(2476);
            mlgVar4.V(R4, 5);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "methods", xlg.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe1.i(android.os.Bundle):void");
    }
}
