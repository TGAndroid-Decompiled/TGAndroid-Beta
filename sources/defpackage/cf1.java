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
public final class cf1 extends gha {
    public static final el6 m = new el6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final oag e;
    public final bf1 f;
    public final ueg g;
    public final kii h;
    public ghg i;
    public ai9 j;
    public CastDevice k;
    public x6b l;

    public cf1(Context context, String str, String str2, bf1 bf1Var, ueg uegVar, kii kiiVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = bf1Var;
        this.g = uegVar;
        this.h = kiiVar;
        nr5 f = f();
        d8g d8gVar = new d8g(this);
        el6 el6Var = c9g.a;
        oag oagVar = null;
        if (f != null) {
            try {
                oagVar = c9g.b(context).Z(bf1Var, f, d8gVar);
            } catch (RemoteException | nn7 e) {
                c9g.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", x9g.class.getSimpleName());
            }
        }
        this.e = oagVar;
    }

    public static void g(cf1 cf1Var, int i) {
        kii kiiVar = cf1Var.h;
        if (kiiVar.q) {
            kiiVar.q = false;
            ai9 ai9Var = kiiVar.n;
            if (ai9Var != null) {
                cdi cdiVar = kiiVar.m;
                dvh.e("Must be called from the main thread.");
                if (cdiVar != null) {
                    ai9Var.i.remove(cdiVar);
                }
            }
            kiiVar.c.T(null);
            un2 un2Var = kiiVar.h;
            if (un2Var != null) {
                un2Var.N();
                un2Var.f = null;
            }
            un2 un2Var2 = kiiVar.i;
            if (un2Var2 != null) {
                un2Var2.N();
                un2Var2.f = null;
            }
            w37 w37Var = kiiVar.p;
            if (w37Var != null) {
                w37Var.h0(null, null);
                kiiVar.p.j0(new MediaMetadataCompat(new Bundle()));
                kiiVar.j(0, null);
            }
            w37 w37Var2 = kiiVar.p;
            if (w37Var2 != null) {
                w37Var2.f0(false);
                j37 j37Var = (j37) kiiVar.p.b;
                MediaSession mediaSession = j37Var.a;
                j37Var.e.kill();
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
                j37Var.b.a.set(null);
                mediaSession.release();
                kiiVar.p = null;
            }
            kiiVar.n = null;
            kiiVar.o = null;
            kiiVar.h();
            if (i == 0) {
                kiiVar.i();
            }
        }
        ghg ghgVar = cf1Var.i;
        if (ghgVar != null) {
            xee b = yee.b();
            b.a = g8h.d;
            b.d = (char) 8403;
            ghgVar.e(1, b.a());
            ghgVar.h();
            te6 te6Var = yd3.s0(ghgVar.g, ghgVar.l, "castDeviceControllerListenerKey").b;
            dvh.i(te6Var, "Key must not be null");
            ghgVar.c(te6Var, 8415);
            cf1Var.i = null;
        }
        cf1Var.k = null;
        ai9 ai9Var2 = cf1Var.j;
        if (ai9Var2 != null) {
            ai9Var2.v(null);
            cf1Var.j = null;
        }
    }

    public static void h(cf1 cf1Var, String str, Task task) {
        el6 el6Var = m;
        oag oagVar = cf1Var.e;
        if (oagVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                jbi jbiVar = (jbi) task.getResult();
                Status status = jbiVar.a;
                if (status.b()) {
                    el6Var.b("%s() -> success result", str);
                    ai9 ai9Var = new ai9(new hbg());
                    cf1Var.j = ai9Var;
                    ai9Var.v(cf1Var.i);
                    cf1Var.j.p(new cdi(cf1Var, (byte) 0));
                    cf1Var.j.u();
                    kii kiiVar = cf1Var.h;
                    ai9 ai9Var2 = cf1Var.j;
                    dvh.e("Must be called from the main thread.");
                    kiiVar.a(ai9Var2, cf1Var.k);
                    ht htVar = jbiVar.b;
                    dvh.h(htVar);
                    String str2 = jbiVar.c;
                    String str3 = jbiVar.d;
                    dvh.h(str3);
                    boolean z = jbiVar.e;
                    dag dagVar = (dag) oagVar;
                    Parcel R = dagVar.R();
                    pig.c(R, htVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    dagVar.V(R, 4);
                    return;
                }
                el6Var.b("%s() -> failure result", str);
                int i = status.a;
                dag dagVar2 = (dag) oagVar;
                Parcel R2 = dagVar2.R();
                R2.writeInt(i);
                dagVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof np) {
                int statusCode = ((np) exception).getStatusCode();
                dag dagVar3 = (dag) oagVar;
                Parcel R3 = dagVar3.R();
                R3.writeInt(statusCode);
                dagVar3.V(R3, 5);
                return;
            }
            dag dagVar4 = (dag) oagVar;
            Parcel R4 = dagVar4.R();
            R4.writeInt(2476);
            dagVar4.V(R4, 5);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "methods", oag.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf1.i(android.os.Bundle):void");
    }
}
