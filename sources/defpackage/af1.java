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
public final class af1 extends dia {
    public static final el6 m = new el6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final cod e;
    public final ze1 f;
    public final msd g;
    public final ewf h;
    public wud i;
    public xi9 j;
    public CastDevice k;
    public ejd l;

    public af1(Context context, String str, String str2, ze1 ze1Var, msd msdVar, ewf ewfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ze1Var;
        this.g = msdVar;
        this.h = ewfVar;
        mr5 f = f();
        old oldVar = new old(this);
        el6 el6Var = qmd.a;
        cod codVar = null;
        if (f != null) {
            try {
                codVar = qmd.b(context).Z(ze1Var, f, oldVar);
            } catch (RemoteException | rn7 e) {
                qmd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", lnd.class.getSimpleName());
            }
        }
        this.e = codVar;
    }

    public static void g(af1 af1Var, int i) {
        ewf ewfVar = af1Var.h;
        if (ewfVar.q) {
            ewfVar.q = false;
            xi9 xi9Var = ewfVar.n;
            if (xi9Var != null) {
                wqf wqfVar = ewfVar.m;
                n7f.e("Must be called from the main thread.");
                if (wqfVar != null) {
                    xi9Var.i.remove(wqfVar);
                }
            }
            ewfVar.c.T(null);
            mo2 mo2Var = ewfVar.h;
            if (mo2Var != null) {
                mo2Var.K();
                mo2Var.f = null;
            }
            mo2 mo2Var2 = ewfVar.i;
            if (mo2Var2 != null) {
                mo2Var2.K();
                mo2Var2.f = null;
            }
            y37 y37Var = ewfVar.p;
            if (y37Var != null) {
                y37Var.l0(null, null);
                ewfVar.p.n0(new MediaMetadataCompat(new Bundle()));
                ewfVar.j(0, null);
            }
            y37 y37Var2 = ewfVar.p;
            if (y37Var2 != null) {
                y37Var2.j0(false);
                l37 l37Var = (l37) ewfVar.p.b;
                MediaSession mediaSession = l37Var.a;
                l37Var.e.kill();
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
                l37Var.b.a.set(null);
                mediaSession.release();
                ewfVar.p = null;
            }
            ewfVar.n = null;
            ewfVar.o = null;
            ewfVar.h();
            if (i == 0) {
                ewfVar.i();
            }
        }
        wud wudVar = af1Var.i;
        if (wudVar != null) {
            dub b = eub.b();
            b.a = cm5.e;
            b.d = (char) 8403;
            wudVar.e(1, b.a());
            wudVar.h();
            re6 re6Var = w64.j0(wudVar.g, wudVar.l, "castDeviceControllerListenerKey").b;
            n7f.i(re6Var, "Key must not be null");
            wudVar.c(re6Var, 8415);
            af1Var.i = null;
        }
        af1Var.k = null;
        xi9 xi9Var2 = af1Var.j;
        if (xi9Var2 != null) {
            xi9Var2.v(null);
            af1Var.j = null;
        }
    }

    public static void h(af1 af1Var, String str, Task task) {
        el6 el6Var = m;
        cod codVar = af1Var.e;
        if (codVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                cpf cpfVar = (cpf) task.getResult();
                Status status = cpfVar.a;
                if (status.b()) {
                    el6Var.b("%s() -> success result", str);
                    xi9 xi9Var = new xi9(new wod());
                    af1Var.j = xi9Var;
                    xi9Var.v(af1Var.i);
                    af1Var.j.p(new wqf(af1Var, (byte) 0));
                    af1Var.j.u();
                    ewf ewfVar = af1Var.h;
                    xi9 xi9Var2 = af1Var.j;
                    n7f.e("Must be called from the main thread.");
                    ewfVar.a(xi9Var2, af1Var.k);
                    vs vsVar = cpfVar.b;
                    n7f.h(vsVar);
                    String str2 = cpfVar.c;
                    String str3 = cpfVar.d;
                    n7f.h(str3);
                    boolean z = cpfVar.e;
                    rnd rndVar = (rnd) codVar;
                    Parcel R = rndVar.R();
                    ewd.c(R, vsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    rndVar.V(R, 4);
                    return;
                }
                el6Var.b("%s() -> failure result", str);
                int i = status.a;
                rnd rndVar2 = (rnd) codVar;
                Parcel R2 = rndVar2.R();
                R2.writeInt(i);
                rndVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof bp) {
                int statusCode = ((bp) exception).getStatusCode();
                rnd rndVar3 = (rnd) codVar;
                Parcel R3 = rndVar3.R();
                R3.writeInt(statusCode);
                rndVar3.V(R3, 5);
                return;
            }
            rnd rndVar4 = (rnd) codVar;
            Parcel R4 = rndVar4.R();
            R4.writeInt(2476);
            rndVar4.V(R4, 5);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "methods", cod.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af1.i(android.os.Bundle):void");
    }
}
