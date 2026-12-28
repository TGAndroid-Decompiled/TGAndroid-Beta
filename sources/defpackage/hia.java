package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class hia {
    public static final el6 c = new el6("SessionManager", null);
    public final wcg a;
    public final Context b;

    public hia(wcg wcgVar, Context context) {
        this.a = wcgVar;
        this.b = context;
    }

    public final void a(iia iiaVar) {
        dvh.e("Must be called from the main thread.");
        try {
            wcg wcgVar = this.a;
            nfg nfgVar = new nfg(iiaVar);
            Parcel R = wcgVar.R();
            pig.d(R, nfgVar);
            wcgVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", wcg.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        el6 el6Var = c;
        dvh.e("Must be called from the main thread.");
        try {
            Log.i(el6Var.a, el6Var.d("End session for %s", this.b.getPackageName()));
            wcg wcgVar = this.a;
            Parcel R = wcgVar.R();
            int i = pig.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            wcgVar.V(R, 6);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", wcg.class.getSimpleName());
        }
    }

    public final cf1 c() {
        dvh.e("Must be called from the main thread.");
        gha d = d();
        if (d != null && (d instanceof cf1)) {
            return (cf1) d;
        }
        return null;
    }

    public final gha d() {
        dvh.e("Must be called from the main thread.");
        try {
            wcg wcgVar = this.a;
            Parcel T = wcgVar.T(wcgVar.R(), 1);
            nr5 T2 = oz7.T(T.readStrongBinder());
            T.recycle();
            return (gha) oz7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", wcg.class.getSimpleName());
            return null;
        }
    }
}
