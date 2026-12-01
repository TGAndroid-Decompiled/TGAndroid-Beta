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
public final class ae1 extends tda {
    public static final oh6 m = new oh6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final rid e;
    public final zd1 f;
    public final bnd g;
    public final sqf h;
    public lpd i;
    public pe9 j;
    public CastDevice k;
    public osd l;

    public ae1(Context context, String str, String str2, zd1 zd1Var, bnd bndVar, sqf sqfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = zd1Var;
        this.g = bndVar;
        this.h = sqfVar;
        ao5 f = f();
        dgd dgdVar = new dgd(this);
        oh6 oh6Var = fhd.a;
        rid ridVar = null;
        if (f != null) {
            try {
                ridVar = fhd.b(context).Z(zd1Var, f, dgdVar);
            } catch (RemoteException | lk7 e) {
                fhd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", aid.class.getSimpleName());
            }
        }
        this.e = ridVar;
    }

    public static void g(ae1 ae1Var, int i) {
        sqf sqfVar = ae1Var.h;
        if (sqfVar.q) {
            sqfVar.q = false;
            pe9 pe9Var = sqfVar.n;
            if (pe9Var != null) {
                klf klfVar = sqfVar.m;
                x1f.e("Must be called from the main thread.");
                if (klfVar != null) {
                    pe9Var.i.remove(klfVar);
                }
            }
            sqfVar.c.T(null);
            dn2 dn2Var = sqfVar.h;
            if (dn2Var != null) {
                dn2Var.K();
                dn2Var.f = null;
            }
            dn2 dn2Var2 = sqfVar.i;
            if (dn2Var2 != null) {
                dn2Var2.K();
                dn2Var2.f = null;
            }
            u07 u07Var = sqfVar.p;
            if (u07Var != null) {
                u07Var.p0(null, null);
                sqfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                sqfVar.j(0, null);
            }
            u07 u07Var2 = sqfVar.p;
            if (u07Var2 != null) {
                u07Var2.m0(false);
                h07 h07Var = (h07) sqfVar.p.b;
                MediaSession mediaSession = h07Var.a;
                h07Var.e.kill();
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
                h07Var.b.a.set(null);
                mediaSession.release();
                sqfVar.p = null;
            }
            sqfVar.n = null;
            sqfVar.o = null;
            sqfVar.h();
            if (i == 0) {
                sqfVar.i();
            }
        }
        lpd lpdVar = ae1Var.i;
        if (lpdVar != null) {
            apb b = bpb.b();
            b.a = pi5.e;
            b.d = (char) 8403;
            lpdVar.e(1, b.a());
            lpdVar.h();
            cb6 cb6Var = eo3.z(lpdVar.g, lpdVar.l, "castDeviceControllerListenerKey").b;
            x1f.i(cb6Var, "Key must not be null");
            lpdVar.c(cb6Var, 8415);
            ae1Var.i = null;
        }
        ae1Var.k = null;
        pe9 pe9Var2 = ae1Var.j;
        if (pe9Var2 != null) {
            pe9Var2.v(null);
            ae1Var.j = null;
        }
    }

    public static void h(ae1 ae1Var, String str, Task task) {
        oh6 oh6Var = m;
        rid ridVar = ae1Var.e;
        if (ridVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                rjf rjfVar = (rjf) task.getResult();
                Status status = rjfVar.a;
                if (status.b()) {
                    oh6Var.b("%s() -> success result", str);
                    pe9 pe9Var = new pe9(new kjd());
                    ae1Var.j = pe9Var;
                    pe9Var.v(ae1Var.i);
                    ae1Var.j.p(new klf(ae1Var, (byte) 0));
                    ae1Var.j.u();
                    sqf sqfVar = ae1Var.h;
                    pe9 pe9Var2 = ae1Var.j;
                    x1f.e("Must be called from the main thread.");
                    sqfVar.a(pe9Var2, ae1Var.k);
                    vr vrVar = rjfVar.b;
                    x1f.h(vrVar);
                    String str2 = rjfVar.c;
                    String str3 = rjfVar.d;
                    x1f.h(str3);
                    boolean z = rjfVar.e;
                    gid gidVar = (gid) ridVar;
                    Parcel R = gidVar.R();
                    tqd.c(R, vrVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    gidVar.V(R, 4);
                    return;
                }
                oh6Var.b("%s() -> failure result", str);
                int i = status.a;
                gid gidVar2 = (gid) ridVar;
                Parcel R2 = gidVar2.R();
                R2.writeInt(i);
                gidVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof zn) {
                int statusCode = ((zn) exception).getStatusCode();
                gid gidVar3 = (gid) ridVar;
                Parcel R3 = gidVar3.R();
                R3.writeInt(statusCode);
                gidVar3.V(R3, 5);
                return;
            }
            gid gidVar4 = (gid) ridVar;
            Parcel R4 = gidVar4.R();
            R4.writeInt(2476);
            gidVar4.V(R4, 5);
        } catch (RemoteException e) {
            oh6Var.a(e, "Unable to call %s on %s.", "methods", rid.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae1.i(android.os.Bundle):void");
    }
}
