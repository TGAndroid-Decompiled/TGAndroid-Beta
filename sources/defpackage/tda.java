package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class tda {
    public static final ii6 c = new ii6("SessionManager", null);
    public final fog a;
    public final Context b;

    public tda(fog fogVar, Context context) {
        this.a = fogVar;
        this.b = context;
    }

    public final void a(uda udaVar) {
        z6i.e("Must be called from the main thread.");
        try {
            fog fogVar = this.a;
            yqg yqgVar = new yqg(udaVar);
            Parcel R = fogVar.R();
            ytg.d(R, yqgVar);
            fogVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", fog.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ii6 ii6Var = c;
        z6i.e("Must be called from the main thread.");
        try {
            Log.i(ii6Var.a, ii6Var.d("End session for %s", this.b.getPackageName()));
            fog fogVar = this.a;
            Parcel R = fogVar.R();
            int i = ytg.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            fogVar.V(R, 6);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", fog.class.getSimpleName());
        }
    }

    public final oe1 c() {
        z6i.e("Must be called from the main thread.");
        tca d = d();
        if (d != null && (d instanceof oe1)) {
            return (oe1) d;
        }
        return null;
    }

    public final tca d() {
        z6i.e("Must be called from the main thread.");
        try {
            fog fogVar = this.a;
            Parcel T = fogVar.T(fogVar.R(), 1);
            jo5 T2 = nw7.T(T.readStrongBinder());
            T.recycle();
            return (tca) nw7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", fog.class.getSimpleName());
            return null;
        }
    }
}
