package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class uda {
    public static final rg6 c = new rg6("SessionManager", null);
    public final vjd a;
    public final Context b;

    public uda(vjd vjdVar, Context context) {
        this.a = vjdVar;
        this.b = context;
    }

    public final void a(vda vdaVar) {
        r0f.e("Must be called from the main thread.");
        try {
            vjd vjdVar = this.a;
            pmd pmdVar = new pmd(vdaVar);
            Parcel R = vjdVar.R();
            ppd.d(R, pmdVar);
            vjdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", vjd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        rg6 rg6Var = c;
        r0f.e("Must be called from the main thread.");
        try {
            Log.i(rg6Var.a, rg6Var.d("End session for %s", this.b.getPackageName()));
            vjd vjdVar = this.a;
            Parcel R = vjdVar.R();
            int i = ppd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            vjdVar.V(R, 6);
        } catch (RemoteException e) {
            rg6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", vjd.class.getSimpleName());
        }
    }

    public final od1 c() {
        r0f.e("Must be called from the main thread.");
        oca d = d();
        if (d != null && (d instanceof od1)) {
            return (od1) d;
        }
        return null;
    }

    public final oca d() {
        r0f.e("Must be called from the main thread.");
        try {
            vjd vjdVar = this.a;
            Parcel T = vjdVar.T(vjdVar.R(), 1);
            dn5 T2 = eu7.T(T.readStrongBinder());
            T.recycle();
            return (oca) eu7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", vjd.class.getSimpleName());
            return null;
        }
    }
}
