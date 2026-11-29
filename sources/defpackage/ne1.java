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
public final class ne1 extends oba {
    public static final hg6 m = new hg6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final hgd e;
    public final me1 f;
    public final qkd g;
    public final jof h;
    public and i;
    public nc9 j;
    public CastDevice k;
    public u6e l;

    public ne1(Context context, String str, String str2, me1 me1Var, qkd qkdVar, jof jofVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = me1Var;
        this.g = qkdVar;
        this.h = jofVar;
        um5 f = f();
        tdd tddVar = new tdd(this);
        hg6 hg6Var = ved.a;
        hgd hgdVar = null;
        if (f != null) {
            try {
                hgdVar = ved.b(context).Z(me1Var, f, tddVar);
            } catch (RemoteException | dj7 e) {
                ved.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", qfd.class.getSimpleName());
            }
        }
        this.e = hgdVar;
    }

    public static void g(ne1 ne1Var, int i) {
        jof jofVar = ne1Var.h;
        if (jofVar.q) {
            jofVar.q = false;
            nc9 nc9Var = jofVar.n;
            if (nc9Var != null) {
                bjf bjfVar = jofVar.m;
                hze.e("Must be called from the main thread.");
                if (bjfVar != null) {
                    nc9Var.i.remove(bjfVar);
                }
            }
            jofVar.c.T(null);
            hn2 hn2Var = jofVar.h;
            if (hn2Var != null) {
                hn2Var.J();
                hn2Var.f = null;
            }
            hn2 hn2Var2 = jofVar.i;
            if (hn2Var2 != null) {
                hn2Var2.J();
                hn2Var2.f = null;
            }
            oz6 oz6Var = jofVar.p;
            if (oz6Var != null) {
                oz6Var.l0(null, null);
                jofVar.p.o0(new MediaMetadataCompat(new Bundle()));
                jofVar.j(0, null);
            }
            oz6 oz6Var2 = jofVar.p;
            if (oz6Var2 != null) {
                oz6Var2.j0(false);
                bz6 bz6Var = (bz6) jofVar.p.b;
                MediaSession mediaSession = bz6Var.a;
                bz6Var.e.kill();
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
                bz6Var.b.a.set(null);
                mediaSession.release();
                jofVar.p = null;
            }
            jofVar.n = null;
            jofVar.o = null;
            jofVar.h();
            if (i == 0) {
                jofVar.i();
            }
        }
        and andVar = ne1Var.i;
        if (andVar != null) {
            xmb b = ymb.b();
            b.a = jh5.e;
            b.d = (char) 8403;
            andVar.e(1, b.a());
            andVar.h();
            w96 w96Var = a54.I(andVar.g, andVar.l, "castDeviceControllerListenerKey").b;
            hze.i(w96Var, "Key must not be null");
            andVar.c(w96Var, 8415);
            ne1Var.i = null;
        }
        ne1Var.k = null;
        nc9 nc9Var2 = ne1Var.j;
        if (nc9Var2 != null) {
            nc9Var2.v(null);
            ne1Var.j = null;
        }
    }

    public static void h(ne1 ne1Var, String str, Task task) {
        hg6 hg6Var = m;
        hgd hgdVar = ne1Var.e;
        if (hgdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                ihf ihfVar = (ihf) task.getResult();
                Status status = ihfVar.a;
                if (status.b()) {
                    hg6Var.b("%s() -> success result", str);
                    nc9 nc9Var = new nc9(new ahd());
                    ne1Var.j = nc9Var;
                    nc9Var.v(ne1Var.i);
                    ne1Var.j.p(new bjf(ne1Var, (byte) 0));
                    ne1Var.j.u();
                    jof jofVar = ne1Var.h;
                    nc9 nc9Var2 = ne1Var.j;
                    hze.e("Must be called from the main thread.");
                    jofVar.a(nc9Var2, ne1Var.k);
                    ws wsVar = ihfVar.b;
                    hze.h(wsVar);
                    String str2 = ihfVar.c;
                    String str3 = ihfVar.d;
                    hze.h(str3);
                    boolean z = ihfVar.e;
                    wfd wfdVar = (wfd) hgdVar;
                    Parcel R = wfdVar.R();
                    jod.c(R, wsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    wfdVar.V(R, 4);
                    return;
                }
                hg6Var.b("%s() -> failure result", str);
                int i = status.a;
                wfd wfdVar2 = (wfd) hgdVar;
                Parcel R2 = wfdVar2.R();
                R2.writeInt(i);
                wfdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof bp) {
                int statusCode = ((bp) exception).getStatusCode();
                wfd wfdVar3 = (wfd) hgdVar;
                Parcel R3 = wfdVar3.R();
                R3.writeInt(statusCode);
                wfdVar3.V(R3, 5);
                return;
            }
            wfd wfdVar4 = (wfd) hgdVar;
            Parcel R4 = wfdVar4.R();
            R4.writeInt(2476);
            wfdVar4.V(R4, 5);
        } catch (RemoteException e) {
            hg6Var.a(e, "Unable to call %s on %s.", "methods", hgd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne1.i(android.os.Bundle):void");
    }
}
