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
public final class df1 extends aja {
    public static final zl6 m = new zl6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final ieg e;
    public final cf1 f;
    public final oig g;
    public final emi h;
    public alg i;
    public sj9 j;
    public CastDevice k;
    public q8b l;

    public df1(Context context, String str, String str2, cf1 cf1Var, oig oigVar, emi emiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = cf1Var;
        this.g = oigVar;
        this.h = emiVar;
        pr5 f = f();
        xbg xbgVar = new xbg(this);
        zl6 zl6Var = wcg.a;
        ieg iegVar = null;
        if (f != null) {
            try {
                iegVar = wcg.b(context).Z(cf1Var, f, xbgVar);
            } catch (RemoteException | so7 e) {
                wcg.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", rdg.class.getSimpleName());
            }
        }
        this.e = iegVar;
    }

    public static void g(df1 df1Var, int i) {
        emi emiVar = df1Var.h;
        if (emiVar.q) {
            emiVar.q = false;
            sj9 sj9Var = emiVar.n;
            if (sj9Var != null) {
                wgi wgiVar = emiVar.m;
                ryh.e("Must be called from the main thread.");
                if (wgiVar != null) {
                    sj9Var.i.remove(wgiVar);
                }
            }
            emiVar.c.T(null);
            vn2 vn2Var = emiVar.h;
            if (vn2Var != null) {
                vn2Var.N();
                vn2Var.f = null;
            }
            vn2 vn2Var2 = emiVar.i;
            if (vn2Var2 != null) {
                vn2Var2.N();
                vn2Var2.f = null;
            }
            d57 d57Var = emiVar.p;
            if (d57Var != null) {
                d57Var.h0(null, null);
                emiVar.p.j0(new MediaMetadataCompat(new Bundle()));
                emiVar.j(0, null);
            }
            d57 d57Var2 = emiVar.p;
            if (d57Var2 != null) {
                d57Var2.f0(false);
                q47 q47Var = (q47) emiVar.p.b;
                MediaSession mediaSession = q47Var.a;
                q47Var.e.kill();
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
                q47Var.b.a.set(null);
                mediaSession.release();
                emiVar.p = null;
            }
            emiVar.n = null;
            emiVar.o = null;
            emiVar.h();
            if (i == 0) {
                emiVar.i();
            }
        }
        alg algVar = df1Var.i;
        if (algVar != null) {
            the b = uhe.b();
            b.a = ach.d;
            b.d = (char) 8403;
            algVar.e(1, b.a());
            algVar.h();
            xe6 xe6Var = zd3.q0(algVar.g, algVar.l, "castDeviceControllerListenerKey").b;
            ryh.i(xe6Var, "Key must not be null");
            algVar.c(xe6Var, 8415);
            df1Var.i = null;
        }
        df1Var.k = null;
        sj9 sj9Var2 = df1Var.j;
        if (sj9Var2 != null) {
            sj9Var2.v(null);
            df1Var.j = null;
        }
    }

    public static void h(df1 df1Var, String str, Task task) {
        zl6 zl6Var = m;
        ieg iegVar = df1Var.e;
        if (iegVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                cfi cfiVar = (cfi) task.getResult();
                Status status = cfiVar.a;
                if (status.b()) {
                    zl6Var.b("%s() -> success result", str);
                    sj9 sj9Var = new sj9(new bfg());
                    df1Var.j = sj9Var;
                    sj9Var.v(df1Var.i);
                    df1Var.j.p(new wgi(df1Var, (byte) 0));
                    df1Var.j.u();
                    emi emiVar = df1Var.h;
                    sj9 sj9Var2 = df1Var.j;
                    ryh.e("Must be called from the main thread.");
                    emiVar.a(sj9Var2, df1Var.k);
                    ht htVar = cfiVar.b;
                    ryh.h(htVar);
                    String str2 = cfiVar.c;
                    String str3 = cfiVar.d;
                    ryh.h(str3);
                    boolean z = cfiVar.e;
                    xdg xdgVar = (xdg) iegVar;
                    Parcel R = xdgVar.R();
                    jmg.c(R, htVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    xdgVar.V(R, 4);
                    return;
                }
                zl6Var.b("%s() -> failure result", str);
                int i = status.a;
                xdg xdgVar2 = (xdg) iegVar;
                Parcel R2 = xdgVar2.R();
                R2.writeInt(i);
                xdgVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof np) {
                int statusCode = ((np) exception).getStatusCode();
                xdg xdgVar3 = (xdg) iegVar;
                Parcel R3 = xdgVar3.R();
                R3.writeInt(statusCode);
                xdgVar3.V(R3, 5);
                return;
            }
            xdg xdgVar4 = (xdg) iegVar;
            Parcel R4 = xdgVar4.R();
            R4.writeInt(2476);
            xdgVar4.V(R4, 5);
        } catch (RemoteException e) {
            zl6Var.a(e, "Unable to call %s on %s.", "methods", ieg.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df1.i(android.os.Bundle):void");
    }
}
