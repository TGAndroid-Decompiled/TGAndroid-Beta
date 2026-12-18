package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class gra {
    public static final jq6 c = new jq6("SessionManager", null);
    public final t0e a;
    public final Context b;

    public gra(t0e t0eVar, Context context) {
        this.a = t0eVar;
        this.b = context;
    }

    public final void a(hra hraVar) {
        mif.e("Must be called from the main thread.");
        try {
            t0e t0eVar = this.a;
            l3e l3eVar = new l3e(hraVar);
            Parcel R = t0eVar.R();
            l6e.d(R, l3eVar);
            t0eVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", t0e.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        jq6 jq6Var = c;
        mif.e("Must be called from the main thread.");
        try {
            Log.i(jq6Var.a, jq6Var.d("End session for %s", this.b.getPackageName()));
            t0e t0eVar = this.a;
            Parcel R = t0eVar.R();
            int i = l6e.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            t0eVar.V(R, 6);
        } catch (RemoteException e) {
            jq6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", t0e.class.getSimpleName());
        }
    }

    public final rf1 c() {
        mif.e("Must be called from the main thread.");
        aqa d = d();
        if (d != null && (d instanceof rf1)) {
            return (rf1) d;
        }
        return null;
    }

    public final aqa d() {
        mif.e("Must be called from the main thread.");
        try {
            t0e t0eVar = this.a;
            Parcel T = t0eVar.T(t0eVar.R(), 1);
            ew5 T2 = l58.T(T.readStrongBinder());
            T.recycle();
            return (aqa) l58.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", t0e.class.getSimpleName());
            return null;
        }
    }
}
