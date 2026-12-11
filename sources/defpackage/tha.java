package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class tha {
    public static final dk6 c = new dk6("SessionManager", null);
    public final fod a;
    public final Context b;

    public tha(fod fodVar, Context context) {
        this.a = fodVar;
        this.b = context;
    }

    public final void a(uha uhaVar) {
        f5f.e("Must be called from the main thread.");
        try {
            fod fodVar = this.a;
            zqd zqdVar = new zqd(uhaVar);
            Parcel R = fodVar.R();
            ztd.d(R, zqdVar);
            fodVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", fod.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        dk6 dk6Var = c;
        f5f.e("Must be called from the main thread.");
        try {
            Log.i(dk6Var.a, dk6Var.d("End session for %s", this.b.getPackageName()));
            fod fodVar = this.a;
            Parcel R = fodVar.R();
            int i = ztd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            fodVar.V(R, 6);
        } catch (RemoteException e) {
            dk6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", fod.class.getSimpleName());
        }
    }

    public final we1 c() {
        f5f.e("Must be called from the main thread.");
        nga d = d();
        if (d != null && (d instanceof we1)) {
            return (we1) d;
        }
        return null;
    }

    public final nga d() {
        f5f.e("Must be called from the main thread.");
        try {
            fod fodVar = this.a;
            Parcel T = fodVar.T(fodVar.R(), 1);
            mq5 T2 = hy7.T(T.readStrongBinder());
            T.recycle();
            return (nga) hy7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", fod.class.getSimpleName());
            return null;
        }
    }
}
