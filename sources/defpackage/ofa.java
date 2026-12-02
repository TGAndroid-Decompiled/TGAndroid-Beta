package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class ofa {
    public static final ji6 c = new ji6("SessionManager", null);
    public final zld a;
    public final Context b;

    public ofa(zld zldVar, Context context) {
        this.a = zldVar;
        this.b = context;
    }

    public final void a(pfa pfaVar) {
        v2f.e("Must be called from the main thread.");
        try {
            zld zldVar = this.a;
            uod uodVar = new uod(pfaVar);
            Parcel R = zldVar.R();
            trd.d(R, uodVar);
            zldVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", zld.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ji6 ji6Var = c;
        v2f.e("Must be called from the main thread.");
        try {
            Log.i(ji6Var.a, ji6Var.d("End session for %s", this.b.getPackageName()));
            zld zldVar = this.a;
            Parcel R = zldVar.R();
            int i = trd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            zldVar.V(R, 6);
        } catch (RemoteException e) {
            ji6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", zld.class.getSimpleName());
        }
    }

    public final me1 c() {
        v2f.e("Must be called from the main thread.");
        iea d = d();
        if (d != null && (d instanceof me1)) {
            return (me1) d;
        }
        return null;
    }

    public final iea d() {
        v2f.e("Must be called from the main thread.");
        try {
            zld zldVar = this.a;
            Parcel T = zldVar.T(zldVar.R(), 1);
            vo5 T2 = zv7.T(T.readStrongBinder());
            T.recycle();
            return (iea) zv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", zld.class.getSimpleName());
            return null;
        }
    }
}
