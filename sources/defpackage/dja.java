package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class dja {
    public static final zk6 c = new zk6("SessionManager", null);
    public final xpd a;
    public final Context b;

    public dja(xpd xpdVar, Context context) {
        this.a = xpdVar;
        this.b = context;
    }

    public final void a(eja ejaVar) {
        z6f.e("Must be called from the main thread.");
        try {
            xpd xpdVar = this.a;
            rsd rsdVar = new rsd(ejaVar);
            Parcel R = xpdVar.R();
            qvd.d(R, rsdVar);
            xpdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", xpd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        zk6 zk6Var = c;
        z6f.e("Must be called from the main thread.");
        try {
            Log.i(zk6Var.a, zk6Var.d("End session for %s", this.b.getPackageName()));
            xpd xpdVar = this.a;
            Parcel R = xpdVar.R();
            int i = qvd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            xpdVar.V(R, 6);
        } catch (RemoteException e) {
            zk6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", xpd.class.getSimpleName());
        }
    }

    public final af1 c() {
        z6f.e("Must be called from the main thread.");
        xha d = d();
        if (d != null && (d instanceof af1)) {
            return (af1) d;
        }
        return null;
    }

    public final xha d() {
        z6f.e("Must be called from the main thread.");
        try {
            xpd xpdVar = this.a;
            Parcel T = xpdVar.T(xpdVar.R(), 1);
            hr5 T2 = ez7.T(T.readStrongBinder());
            T.recycle();
            return (xha) ez7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", xpd.class.getSimpleName());
            return null;
        }
    }
}
