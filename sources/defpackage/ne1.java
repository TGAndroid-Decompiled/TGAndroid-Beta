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
public final class ne1 extends pfa {
    public static final ui6 m = new ui6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final fld e;
    public final me1 f;
    public final qpd g;
    public final gtf h;
    public asd i;
    public kg9 j;
    public CastDevice k;
    public hkd l;

    public ne1(Context context, String str, String str2, me1 me1Var, qpd qpdVar, gtf gtfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = me1Var;
        this.g = qpdVar;
        this.h = gtfVar;
        dp5 f = f();
        qid qidVar = new qid(this);
        ui6 ui6Var = sjd.a;
        fld fldVar = null;
        if (f != null) {
            try {
                fldVar = sjd.b(context).Z(me1Var, f, qidVar);
            } catch (RemoteException | pl7 e) {
                sjd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", okd.class.getSimpleName());
            }
        }
        this.e = fldVar;
    }

    public static void g(ne1 ne1Var, int i) {
        gtf gtfVar = ne1Var.h;
        if (gtfVar.q) {
            gtfVar.q = false;
            kg9 kg9Var = gtfVar.n;
            if (kg9Var != null) {
                ynf ynfVar = gtfVar.m;
                n4f.e("Must be called from the main thread.");
                if (ynfVar != null) {
                    kg9Var.i.remove(ynfVar);
                }
            }
            gtfVar.c.T(null);
            rn2 rn2Var = gtfVar.h;
            if (rn2Var != null) {
                rn2Var.K();
                rn2Var.f = null;
            }
            rn2 rn2Var2 = gtfVar.i;
            if (rn2Var2 != null) {
                rn2Var2.K();
                rn2Var2.f = null;
            }
            z17 z17Var = gtfVar.p;
            if (z17Var != null) {
                z17Var.q0(null, null);
                gtfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                gtfVar.j(0, null);
            }
            z17 z17Var2 = gtfVar.p;
            if (z17Var2 != null) {
                z17Var2.n0(false);
                m17 m17Var = (m17) gtfVar.p.b;
                MediaSession mediaSession = m17Var.a;
                m17Var.e.kill();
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
                m17Var.b.a.set(null);
                mediaSession.release();
                gtfVar.p = null;
            }
            gtfVar.n = null;
            gtfVar.o = null;
            gtfVar.h();
            if (i == 0) {
                gtfVar.i();
            }
        }
        asd asdVar = ne1Var.i;
        if (asdVar != null) {
            grb b = hrb.b();
            b.a = tj5.e;
            b.d = (char) 8403;
            asdVar.e(1, b.a());
            asdVar.h();
            hc6 hc6Var = ap3.u(asdVar.g, asdVar.l, "castDeviceControllerListenerKey").b;
            n4f.i(hc6Var, "Key must not be null");
            asdVar.c(hc6Var, 8415);
            ne1Var.i = null;
        }
        ne1Var.k = null;
        kg9 kg9Var2 = ne1Var.j;
        if (kg9Var2 != null) {
            kg9Var2.v(null);
            ne1Var.j = null;
        }
    }

    public static void h(ne1 ne1Var, String str, Task task) {
        ui6 ui6Var = m;
        fld fldVar = ne1Var.e;
        if (fldVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                fmf fmfVar = (fmf) task.getResult();
                Status status = fmfVar.a;
                if (status.b()) {
                    ui6Var.b("%s() -> success result", str);
                    kg9 kg9Var = new kg9(new zld());
                    ne1Var.j = kg9Var;
                    kg9Var.v(ne1Var.i);
                    ne1Var.j.p(new ynf(ne1Var, (byte) 0));
                    ne1Var.j.u();
                    gtf gtfVar = ne1Var.h;
                    kg9 kg9Var2 = ne1Var.j;
                    n4f.e("Must be called from the main thread.");
                    gtfVar.a(kg9Var2, ne1Var.k);
                    js jsVar = fmfVar.b;
                    n4f.h(jsVar);
                    String str2 = fmfVar.c;
                    String str3 = fmfVar.d;
                    n4f.h(str3);
                    boolean z = fmfVar.e;
                    ukd ukdVar = (ukd) fldVar;
                    Parcel R = ukdVar.R();
                    itd.c(R, jsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    ukdVar.V(R, 4);
                    return;
                }
                ui6Var.b("%s() -> failure result", str);
                int i = status.a;
                ukd ukdVar2 = (ukd) fldVar;
                Parcel R2 = ukdVar2.R();
                R2.writeInt(i);
                ukdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof oo) {
                int statusCode = ((oo) exception).getStatusCode();
                ukd ukdVar3 = (ukd) fldVar;
                Parcel R3 = ukdVar3.R();
                R3.writeInt(statusCode);
                ukdVar3.V(R3, 5);
                return;
            }
            ukd ukdVar4 = (ukd) fldVar;
            Parcel R4 = ukdVar4.R();
            R4.writeInt(2476);
            ukdVar4.V(R4, 5);
        } catch (RemoteException e) {
            ui6Var.a(e, "Unable to call %s on %s.", "methods", fld.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne1.i(android.os.Bundle):void");
    }
}
