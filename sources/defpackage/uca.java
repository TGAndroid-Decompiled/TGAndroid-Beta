package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class uca {
    public static final hg6 c = new hg6("SessionManager", null);
    public final pid a;
    public final Context b;

    public uca(pid pidVar, Context context) {
        this.a = pidVar;
        this.b = context;
    }

    public final void a(vca vcaVar) {
        hze.e("Must be called from the main thread.");
        try {
            pid pidVar = this.a;
            jld jldVar = new jld(vcaVar);
            Parcel R = pidVar.R();
            jod.d(R, jldVar);
            pidVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", pid.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        hg6 hg6Var = c;
        hze.e("Must be called from the main thread.");
        try {
            Log.i(hg6Var.a, hg6Var.d("End session for %s", this.b.getPackageName()));
            pid pidVar = this.a;
            Parcel R = pidVar.R();
            int i = jod.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            pidVar.V(R, 6);
        } catch (RemoteException e) {
            hg6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", pid.class.getSimpleName());
        }
    }

    public final ne1 c() {
        hze.e("Must be called from the main thread.");
        oba d = d();
        if (d != null && (d instanceof ne1)) {
            return (ne1) d;
        }
        return null;
    }

    public final oba d() {
        hze.e("Must be called from the main thread.");
        try {
            pid pidVar = this.a;
            Parcel T = pidVar.T(pidVar.R(), 1);
            um5 T2 = gt7.T(T.readStrongBinder());
            T.recycle();
            return (oba) gt7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", pid.class.getSimpleName());
            return null;
        }
    }
}
