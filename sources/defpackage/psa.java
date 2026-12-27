package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class psa {
    public static final lr6 c = new lr6("SessionManager", null);
    public final omf a;
    public final Context b;

    public psa(omf omfVar, Context context) {
        this.a = omfVar;
        this.b = context;
    }

    public final void a(qsa qsaVar) {
        g4h.e("Must be called from the main thread.");
        try {
            omf omfVar = this.a;
            hpf hpfVar = new hpf(qsaVar);
            Parcel R = omfVar.R();
            hsf.d(R, hpfVar);
            omfVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", omf.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        lr6 lr6Var = c;
        g4h.e("Must be called from the main thread.");
        try {
            Log.i(lr6Var.a, lr6Var.d("End session for %s", this.b.getPackageName()));
            omf omfVar = this.a;
            Parcel R = omfVar.R();
            int i = hsf.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            omfVar.V(R, 6);
        } catch (RemoteException e) {
            lr6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", omf.class.getSimpleName());
        }
    }

    public final lg1 c() {
        g4h.e("Must be called from the main thread.");
        jra d = d();
        if (d != null && (d instanceof lg1)) {
            return (lg1) d;
        }
        return null;
    }

    public final jra d() {
        g4h.e("Must be called from the main thread.");
        try {
            omf omfVar = this.a;
            Parcel T = omfVar.T(omfVar.R(), 1);
            cx5 T2 = v68.T(T.readStrongBinder());
            T.recycle();
            return (jra) v68.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", omf.class.getSimpleName());
            return null;
        }
    }
}
