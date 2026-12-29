package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class bka {
    public static final zl6 c = new zl6("SessionManager", null);
    public final qgg a;
    public final Context b;

    public bka(qgg qggVar, Context context) {
        this.a = qggVar;
        this.b = context;
    }

    public final void a(cka ckaVar) {
        ryh.e("Must be called from the main thread.");
        try {
            qgg qggVar = this.a;
            hjg hjgVar = new hjg(ckaVar);
            Parcel R = qggVar.R();
            jmg.d(R, hjgVar);
            qggVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", qgg.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        zl6 zl6Var = c;
        ryh.e("Must be called from the main thread.");
        try {
            Log.i(zl6Var.a, zl6Var.d("End session for %s", this.b.getPackageName()));
            qgg qggVar = this.a;
            Parcel R = qggVar.R();
            int i = jmg.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            qggVar.V(R, 6);
        } catch (RemoteException e) {
            zl6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", qgg.class.getSimpleName());
        }
    }

    public final df1 c() {
        ryh.e("Must be called from the main thread.");
        aja d = d();
        if (d != null && (d instanceof df1)) {
            return (df1) d;
        }
        return null;
    }

    public final aja d() {
        ryh.e("Must be called from the main thread.");
        try {
            qgg qggVar = this.a;
            Parcel T = qggVar.T(qggVar.R(), 1);
            pr5 T2 = u08.T(T.readStrongBinder());
            T.recycle();
            return (aja) u08.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", qgg.class.getSimpleName());
            return null;
        }
    }
}
