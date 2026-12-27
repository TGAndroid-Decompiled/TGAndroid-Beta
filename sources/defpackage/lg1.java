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
public final class lg1 extends jra {
    public static final lr6 m = new lr6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final hkf e;
    public final kg1 f;
    public final oof g;
    public final dsh h;
    public yqf i;
    public fr9 j;
    public CastDevice k;
    public tee l;

    public lg1(Context context, String str, String str2, kg1 kg1Var, oof oofVar, dsh dshVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = kg1Var;
        this.g = oofVar;
        this.h = dshVar;
        cx5 f = f();
        whf whfVar = new whf(this);
        lr6 lr6Var = vif.a;
        hkf hkfVar = null;
        if (f != null) {
            try {
                hkfVar = vif.b(context).Z(kg1Var, f, whfVar);
            } catch (RemoteException | qu7 e) {
                vif.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", qjf.class.getSimpleName());
            }
        }
        this.e = hkfVar;
    }

    public static void g(lg1 lg1Var, int i) {
        dsh dshVar = lg1Var.h;
        if (dshVar.q) {
            dshVar.q = false;
            fr9 fr9Var = dshVar.n;
            if (fr9Var != null) {
                umh umhVar = dshVar.m;
                g4h.e("Must be called from the main thread.");
                if (umhVar != null) {
                    fr9Var.i.remove(umhVar);
                }
            }
            dshVar.c.T(null);
            jq2 jq2Var = dshVar.h;
            if (jq2Var != null) {
                jq2Var.J();
                jq2Var.f = null;
            }
            jq2 jq2Var2 = dshVar.i;
            if (jq2Var2 != null) {
                jq2Var2.J();
                jq2Var2.f = null;
            }
            ta7 ta7Var = dshVar.p;
            if (ta7Var != null) {
                ta7Var.q0(null, null);
                dshVar.p.t0(new MediaMetadataCompat(new Bundle()));
                dshVar.j(0, null);
            }
            ta7 ta7Var2 = dshVar.p;
            if (ta7Var2 != null) {
                ta7Var2.o0(false);
                ga7 ga7Var = (ga7) dshVar.p.b;
                MediaSession mediaSession = ga7Var.a;
                ga7Var.e.kill();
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
                ga7Var.b.a.set(null);
                mediaSession.release();
                dshVar.p = null;
            }
            dshVar.n = null;
            dshVar.o = null;
            dshVar.h();
            if (i == 0) {
                dshVar.i();
            }
        }
        yqf yqfVar = lg1Var.i;
        if (yqfVar != null) {
            knd b = lnd.b();
            b.a = yhg.d;
            b.d = (char) 8403;
            yqfVar.e(1, b.a());
            yqfVar.h();
            yk6 yk6Var = hk3.z(yqfVar.g, yqfVar.l, "castDeviceControllerListenerKey").b;
            g4h.i(yk6Var, "Key must not be null");
            yqfVar.c(yk6Var, 8415);
            lg1Var.i = null;
        }
        lg1Var.k = null;
        fr9 fr9Var2 = lg1Var.j;
        if (fr9Var2 != null) {
            fr9Var2.v(null);
            lg1Var.j = null;
        }
    }

    public static void h(lg1 lg1Var, String str, Task task) {
        lr6 lr6Var = m;
        hkf hkfVar = lg1Var.e;
        if (hkfVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                blh blhVar = (blh) task.getResult();
                Status status = blhVar.a;
                if (status.b()) {
                    lr6Var.b("%s() -> success result", str);
                    fr9 fr9Var = new fr9(new zkf());
                    lg1Var.j = fr9Var;
                    fr9Var.v(lg1Var.i);
                    lg1Var.j.p(new umh(lg1Var, (byte) 0));
                    lg1Var.j.u();
                    dsh dshVar = lg1Var.h;
                    fr9 fr9Var2 = lg1Var.j;
                    g4h.e("Must be called from the main thread.");
                    dshVar.a(fr9Var2, lg1Var.k);
                    vt vtVar = blhVar.b;
                    g4h.h(vtVar);
                    String str2 = blhVar.c;
                    String str3 = blhVar.d;
                    g4h.h(str3);
                    boolean z = blhVar.e;
                    wjf wjfVar = (wjf) hkfVar;
                    Parcel R = wjfVar.R();
                    hsf.c(R, vtVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    wjfVar.V(R, 4);
                    return;
                }
                lr6Var.b("%s() -> failure result", str);
                int i = status.a;
                wjf wjfVar2 = (wjf) hkfVar;
                Parcel R2 = wjfVar2.R();
                R2.writeInt(i);
                wjfVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof aq) {
                int statusCode = ((aq) exception).getStatusCode();
                wjf wjfVar3 = (wjf) hkfVar;
                Parcel R3 = wjfVar3.R();
                R3.writeInt(statusCode);
                wjfVar3.V(R3, 5);
                return;
            }
            wjf wjfVar4 = (wjf) hkfVar;
            Parcel R4 = wjfVar4.R();
            R4.writeInt(2476);
            wjfVar4.V(R4, 5);
        } catch (RemoteException e) {
            lr6Var.a(e, "Unable to call %s on %s.", "methods", hkf.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg1.i(android.os.Bundle):void");
    }
}
