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
public final class ae1 extends pda {
    public static final oh6 m = new oh6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final nid e;
    public final zd1 f;
    public final xmd g;
    public final oqf h;
    public hpd i;
    public le9 j;
    public CastDevice k;
    public ksd l;

    public ae1(Context context, String str, String str2, zd1 zd1Var, xmd xmdVar, oqf oqfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = zd1Var;
        this.g = xmdVar;
        this.h = oqfVar;
        ao5 f = f();
        zfd zfdVar = new zfd(this);
        oh6 oh6Var = bhd.a;
        nid nidVar = null;
        if (f != null) {
            try {
                nidVar = bhd.b(context).Z(zd1Var, f, zfdVar);
            } catch (RemoteException | kk7 e) {
                bhd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", whd.class.getSimpleName());
            }
        }
        this.e = nidVar;
    }

    public static void g(ae1 ae1Var, int i) {
        oqf oqfVar = ae1Var.h;
        if (oqfVar.q) {
            oqfVar.q = false;
            le9 le9Var = oqfVar.n;
            if (le9Var != null) {
                glf glfVar = oqfVar.m;
                t1f.e("Must be called from the main thread.");
                if (glfVar != null) {
                    le9Var.i.remove(glfVar);
                }
            }
            oqfVar.c.T(null);
            dn2 dn2Var = oqfVar.h;
            if (dn2Var != null) {
                dn2Var.K();
                dn2Var.f = null;
            }
            dn2 dn2Var2 = oqfVar.i;
            if (dn2Var2 != null) {
                dn2Var2.K();
                dn2Var2.f = null;
            }
            u07 u07Var = oqfVar.p;
            if (u07Var != null) {
                u07Var.p0(null, null);
                oqfVar.p.s0(new MediaMetadataCompat(new Bundle()));
                oqfVar.j(0, null);
            }
            u07 u07Var2 = oqfVar.p;
            if (u07Var2 != null) {
                u07Var2.m0(false);
                h07 h07Var = (h07) oqfVar.p.b;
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
                oqfVar.p = null;
            }
            oqfVar.n = null;
            oqfVar.o = null;
            oqfVar.h();
            if (i == 0) {
                oqfVar.i();
            }
        }
        hpd hpdVar = ae1Var.i;
        if (hpdVar != null) {
            wob b = xob.b();
            b.a = pi5.e;
            b.d = (char) 8403;
            hpdVar.e(1, b.a());
            hpdVar.h();
            cb6 cb6Var = eo3.z(hpdVar.g, hpdVar.l, "castDeviceControllerListenerKey").b;
            t1f.i(cb6Var, "Key must not be null");
            hpdVar.c(cb6Var, 8415);
            ae1Var.i = null;
        }
        ae1Var.k = null;
        le9 le9Var2 = ae1Var.j;
        if (le9Var2 != null) {
            le9Var2.v(null);
            ae1Var.j = null;
        }
    }

    public static void h(ae1 ae1Var, String str, Task task) {
        oh6 oh6Var = m;
        nid nidVar = ae1Var.e;
        if (nidVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                njf njfVar = (njf) task.getResult();
                Status status = njfVar.a;
                if (status.b()) {
                    oh6Var.b("%s() -> success result", str);
                    le9 le9Var = new le9(new gjd());
                    ae1Var.j = le9Var;
                    le9Var.v(ae1Var.i);
                    ae1Var.j.p(new glf(ae1Var, (byte) 0));
                    ae1Var.j.u();
                    oqf oqfVar = ae1Var.h;
                    le9 le9Var2 = ae1Var.j;
                    t1f.e("Must be called from the main thread.");
                    oqfVar.a(le9Var2, ae1Var.k);
                    vr vrVar = njfVar.b;
                    t1f.h(vrVar);
                    String str2 = njfVar.c;
                    String str3 = njfVar.d;
                    t1f.h(str3);
                    boolean z = njfVar.e;
                    cid cidVar = (cid) nidVar;
                    Parcel R = cidVar.R();
                    pqd.c(R, vrVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    cidVar.V(R, 4);
                    return;
                }
                oh6Var.b("%s() -> failure result", str);
                int i = status.a;
                cid cidVar2 = (cid) nidVar;
                Parcel R2 = cidVar2.R();
                R2.writeInt(i);
                cidVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof zn) {
                int statusCode = ((zn) exception).getStatusCode();
                cid cidVar3 = (cid) nidVar;
                Parcel R3 = cidVar3.R();
                R3.writeInt(statusCode);
                cidVar3.V(R3, 5);
                return;
            }
            cid cidVar4 = (cid) nidVar;
            Parcel R4 = cidVar4.R();
            R4.writeInt(2476);
            cidVar4.V(R4, 5);
        } catch (RemoteException e) {
            oh6Var.a(e, "Unable to call %s on %s.", "methods", nid.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae1.i(android.os.Bundle):void");
    }
}
