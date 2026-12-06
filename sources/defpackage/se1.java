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
public final class se1 extends aga {
    public static final zi6 m = new zi6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final kld e;
    public final re1 f;
    public final upd g;
    public final mtf h;
    public fsd i;
    public vg9 j;
    public CastDevice k;
    public hje l;

    public se1(Context context, String str, String str2, re1 re1Var, upd updVar, mtf mtfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = re1Var;
        this.g = updVar;
        this.h = mtfVar;
        jp5 f = f();
        wid widVar = new wid(this);
        zi6 zi6Var = yjd.a;
        kld kldVar = null;
        if (f != null) {
            try {
                kldVar = yjd.b(context).Z(re1Var, f, widVar);
            } catch (RemoteException | vl7 e) {
                yjd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", tkd.class.getSimpleName());
            }
        }
        this.e = kldVar;
    }

    public static void g(se1 se1Var, int i) {
        mtf mtfVar = se1Var.h;
        if (mtfVar.q) {
            mtfVar.q = false;
            vg9 vg9Var = mtfVar.n;
            if (vg9Var != null) {
                eof eofVar = mtfVar.m;
                r4f.e("Must be called from the main thread.");
                if (eofVar != null) {
                    vg9Var.i.remove(eofVar);
                }
            }
            mtfVar.c.T(null);
            vn2 vn2Var = mtfVar.h;
            if (vn2Var != null) {
                vn2Var.K();
                vn2Var.f = null;
            }
            vn2 vn2Var2 = mtfVar.i;
            if (vn2Var2 != null) {
                vn2Var2.K();
                vn2Var2.f = null;
            }
            f27 f27Var = mtfVar.p;
            if (f27Var != null) {
                f27Var.p0(null, null);
                mtfVar.p.r0(new MediaMetadataCompat(new Bundle()));
                mtfVar.j(0, null);
            }
            f27 f27Var2 = mtfVar.p;
            if (f27Var2 != null) {
                f27Var2.m0(false);
                s17 s17Var = (s17) mtfVar.p.b;
                MediaSession mediaSession = s17Var.a;
                s17Var.e.kill();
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
                s17Var.b.a.set(null);
                mediaSession.release();
                mtfVar.p = null;
            }
            mtfVar.n = null;
            mtfVar.o = null;
            mtfVar.h();
            if (i == 0) {
                mtfVar.i();
            }
        }
        fsd fsdVar = se1Var.i;
        if (fsdVar != null) {
            nrb b = orb.b();
            b.a = zj5.e;
            b.d = (char) 8403;
            fsdVar.e(1, b.a());
            fsdVar.h();
            mc6 mc6Var = pm4.R(fsdVar.g, fsdVar.l, "castDeviceControllerListenerKey").b;
            r4f.i(mc6Var, "Key must not be null");
            fsdVar.c(mc6Var, 8415);
            se1Var.i = null;
        }
        se1Var.k = null;
        vg9 vg9Var2 = se1Var.j;
        if (vg9Var2 != null) {
            vg9Var2.v(null);
            se1Var.j = null;
        }
    }

    public static void h(se1 se1Var, String str, Task task) {
        zi6 zi6Var = m;
        kld kldVar = se1Var.e;
        if (kldVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                lmf lmfVar = (lmf) task.getResult();
                Status status = lmfVar.a;
                if (status.b()) {
                    zi6Var.b("%s() -> success result", str);
                    vg9 vg9Var = new vg9(new emd());
                    se1Var.j = vg9Var;
                    vg9Var.v(se1Var.i);
                    se1Var.j.p(new eof(se1Var, (byte) 0));
                    se1Var.j.u();
                    mtf mtfVar = se1Var.h;
                    vg9 vg9Var2 = se1Var.j;
                    r4f.e("Must be called from the main thread.");
                    mtfVar.a(vg9Var2, se1Var.k);
                    os osVar = lmfVar.b;
                    r4f.h(osVar);
                    String str2 = lmfVar.c;
                    String str3 = lmfVar.d;
                    r4f.h(str3);
                    boolean z = lmfVar.e;
                    zkd zkdVar = (zkd) kldVar;
                    Parcel R = zkdVar.R();
                    ntd.c(R, osVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    zkdVar.V(R, 4);
                    return;
                }
                zi6Var.b("%s() -> failure result", str);
                int i = status.a;
                zkd zkdVar2 = (zkd) kldVar;
                Parcel R2 = zkdVar2.R();
                R2.writeInt(i);
                zkdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof to) {
                int statusCode = ((to) exception).getStatusCode();
                zkd zkdVar3 = (zkd) kldVar;
                Parcel R3 = zkdVar3.R();
                R3.writeInt(statusCode);
                zkdVar3.V(R3, 5);
                return;
            }
            zkd zkdVar4 = (zkd) kldVar;
            Parcel R4 = zkdVar4.R();
            R4.writeInt(2476);
            zkdVar4.V(R4, 5);
        } catch (RemoteException e) {
            zi6Var.a(e, "Unable to call %s on %s.", "methods", kld.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se1.i(android.os.Bundle):void");
    }
}
