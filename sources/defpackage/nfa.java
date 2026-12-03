package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class nfa {
    public static final ii6 c = new ii6("SessionManager", null);
    public final yld a;
    public final Context b;

    public nfa(yld yldVar, Context context) {
        this.a = yldVar;
        this.b = context;
    }

    public final void a(ofa ofaVar) {
        u2f.e("Must be called from the main thread.");
        try {
            yld yldVar = this.a;
            tod todVar = new tod(ofaVar);
            Parcel R = yldVar.R();
            srd.d(R, todVar);
            yldVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", yld.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ii6 ii6Var = c;
        u2f.e("Must be called from the main thread.");
        try {
            Log.i(ii6Var.a, ii6Var.d("End session for %s", this.b.getPackageName()));
            yld yldVar = this.a;
            Parcel R = yldVar.R();
            int i = srd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            yldVar.V(R, 6);
        } catch (RemoteException e) {
            ii6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", yld.class.getSimpleName());
        }
    }

    public final me1 c() {
        u2f.e("Must be called from the main thread.");
        hea d = d();
        if (d != null && (d instanceof me1)) {
            return (me1) d;
        }
        return null;
    }

    public final hea d() {
        u2f.e("Must be called from the main thread.");
        try {
            yld yldVar = this.a;
            Parcel T = yldVar.T(yldVar.R(), 1);
            uo5 T2 = yv7.T(T.readStrongBinder());
            T.recycle();
            return (hea) yv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", yld.class.getSimpleName());
            return null;
        }
    }
}
