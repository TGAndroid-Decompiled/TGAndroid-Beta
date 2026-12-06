package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class gha {
    public static final zi6 c = new zi6("SessionManager", null);
    public final tnd a;
    public final Context b;

    public gha(tnd tndVar, Context context) {
        this.a = tndVar;
        this.b = context;
    }

    public final void a(hha hhaVar) {
        r4f.e("Must be called from the main thread.");
        try {
            tnd tndVar = this.a;
            nqd nqdVar = new nqd(hhaVar);
            Parcel R = tndVar.R();
            ntd.d(R, nqdVar);
            tndVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", tnd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        zi6 zi6Var = c;
        r4f.e("Must be called from the main thread.");
        try {
            Log.i(zi6Var.a, zi6Var.d("End session for %s", this.b.getPackageName()));
            tnd tndVar = this.a;
            Parcel R = tndVar.R();
            int i = ntd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            tndVar.V(R, 6);
        } catch (RemoteException e) {
            zi6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", tnd.class.getSimpleName());
        }
    }

    public final se1 c() {
        r4f.e("Must be called from the main thread.");
        aga d = d();
        if (d != null && (d instanceof se1)) {
            return (se1) d;
        }
        return null;
    }

    public final aga d() {
        r4f.e("Must be called from the main thread.");
        try {
            tnd tndVar = this.a;
            Parcel T = tndVar.T(tndVar.R(), 1);
            jp5 T2 = px7.T(T.readStrongBinder());
            T.recycle();
            return (aga) px7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", tnd.class.getSimpleName());
            return null;
        }
    }
}
