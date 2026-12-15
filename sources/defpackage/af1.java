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
public final class af1 extends aia {
    public static final bl6 m = new bl6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final ynd e;
    public final ze1 f;
    public final isd g;
    public final awf h;
    public sud i;
    public ui9 j;
    public CastDevice k;
    public ajd l;

    public af1(Context context, String str, String str2, ze1 ze1Var, isd isdVar, awf awfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ze1Var;
        this.g = isdVar;
        this.h = awfVar;
        jr5 f = f();
        kld kldVar = new kld(this);
        bl6 bl6Var = mmd.a;
        ynd yndVar = null;
        if (f != null) {
            try {
                yndVar = mmd.b(context).Z(ze1Var, f, kldVar);
            } catch (RemoteException | on7 e) {
                mmd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", hnd.class.getSimpleName());
            }
        }
        this.e = yndVar;
    }

    public static void g(af1 af1Var, int i) {
        awf awfVar = af1Var.h;
        if (awfVar.q) {
            awfVar.q = false;
            ui9 ui9Var = awfVar.n;
            if (ui9Var != null) {
                sqf sqfVar = awfVar.m;
                j7f.e("Must be called from the main thread.");
                if (sqfVar != null) {
                    ui9Var.i.remove(sqfVar);
                }
            }
            awfVar.c.T(null);
            mo2 mo2Var = awfVar.h;
            if (mo2Var != null) {
                mo2Var.K();
                mo2Var.f = null;
            }
            mo2 mo2Var2 = awfVar.i;
            if (mo2Var2 != null) {
                mo2Var2.K();
                mo2Var2.f = null;
            }
            v37 v37Var = awfVar.p;
            if (v37Var != null) {
                v37Var.l0(null, null);
                awfVar.p.n0(new MediaMetadataCompat(new Bundle()));
                awfVar.j(0, null);
            }
            v37 v37Var2 = awfVar.p;
            if (v37Var2 != null) {
                v37Var2.j0(false);
                i37 i37Var = (i37) awfVar.p.b;
                MediaSession mediaSession = i37Var.a;
                i37Var.e.kill();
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
                i37Var.b.a.set(null);
                mediaSession.release();
                awfVar.p = null;
            }
            awfVar.n = null;
            awfVar.o = null;
            awfVar.h();
            if (i == 0) {
                awfVar.i();
            }
        }
        sud sudVar = af1Var.i;
        if (sudVar != null) {
            xtb b = ytb.b();
            b.a = zl5.e;
            b.d = (char) 8403;
            sudVar.e(1, b.a());
            sudVar.h();
            oe6 oe6Var = v64.j0(sudVar.g, sudVar.l, "castDeviceControllerListenerKey").b;
            j7f.i(oe6Var, "Key must not be null");
            sudVar.c(oe6Var, 8415);
            af1Var.i = null;
        }
        af1Var.k = null;
        ui9 ui9Var2 = af1Var.j;
        if (ui9Var2 != null) {
            ui9Var2.v(null);
            af1Var.j = null;
        }
    }

    public static void h(af1 af1Var, String str, Task task) {
        bl6 bl6Var = m;
        ynd yndVar = af1Var.e;
        if (yndVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                yof yofVar = (yof) task.getResult();
                Status status = yofVar.a;
                if (status.b()) {
                    bl6Var.b("%s() -> success result", str);
                    ui9 ui9Var = new ui9(new sod());
                    af1Var.j = ui9Var;
                    ui9Var.v(af1Var.i);
                    af1Var.j.p(new sqf(af1Var, (byte) 0));
                    af1Var.j.u();
                    awf awfVar = af1Var.h;
                    ui9 ui9Var2 = af1Var.j;
                    j7f.e("Must be called from the main thread.");
                    awfVar.a(ui9Var2, af1Var.k);
                    vs vsVar = yofVar.b;
                    j7f.h(vsVar);
                    String str2 = yofVar.c;
                    String str3 = yofVar.d;
                    j7f.h(str3);
                    boolean z = yofVar.e;
                    nnd nndVar = (nnd) yndVar;
                    Parcel R = nndVar.R();
                    awd.c(R, vsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    nndVar.V(R, 4);
                    return;
                }
                bl6Var.b("%s() -> failure result", str);
                int i = status.a;
                nnd nndVar2 = (nnd) yndVar;
                Parcel R2 = nndVar2.R();
                R2.writeInt(i);
                nndVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof bp) {
                int statusCode = ((bp) exception).getStatusCode();
                nnd nndVar3 = (nnd) yndVar;
                Parcel R3 = nndVar3.R();
                R3.writeInt(statusCode);
                nndVar3.V(R3, 5);
                return;
            }
            nnd nndVar4 = (nnd) yndVar;
            Parcel R4 = nndVar4.R();
            R4.writeInt(2476);
            nndVar4.V(R4, 5);
        } catch (RemoteException e) {
            bl6Var.a(e, "Unable to call %s on %s.", "methods", ynd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af1.i(android.os.Bundle):void");
    }
}
