package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class ofa {
    public static final ki6 c = new ki6("SessionManager", null);
    public final yld a;
    public final Context b;

    public ofa(yld yldVar, Context context) {
        this.a = yldVar;
        this.b = context;
    }

    public final void a(pfa pfaVar) {
        u2f.e("Must be called from the main thread.");
        try {
            yld yldVar = this.a;
            tod todVar = new tod(pfaVar);
            Parcel R = yldVar.R();
            srd.d(R, todVar);
            yldVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", yld.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ki6 ki6Var = c;
        u2f.e("Must be called from the main thread.");
        try {
            Log.i(ki6Var.a, ki6Var.d("End session for %s", this.b.getPackageName()));
            yld yldVar = this.a;
            Parcel R = yldVar.R();
            int i = srd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            yldVar.V(R, 6);
        } catch (RemoteException e) {
            ki6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", yld.class.getSimpleName());
        }
    }

    public final ne1 c() {
        u2f.e("Must be called from the main thread.");
        iea d = d();
        if (d != null && (d instanceof ne1)) {
            return (ne1) d;
        }
        return null;
    }

    public final iea d() {
        u2f.e("Must be called from the main thread.");
        try {
            yld yldVar = this.a;
            Parcel T = yldVar.T(yldVar.R(), 1);
            wo5 T2 = zv7.T(T.readStrongBinder());
            T.recycle();
            return (iea) zv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", yld.class.getSimpleName());
            return null;
        }
    }
}
