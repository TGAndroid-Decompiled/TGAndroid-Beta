package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class gja {
    public static final bl6 c = new bl6("SessionManager", null);
    public final hqd a;
    public final Context b;

    public gja(hqd hqdVar, Context context) {
        this.a = hqdVar;
        this.b = context;
    }

    public final void a(hja hjaVar) {
        j7f.e("Must be called from the main thread.");
        try {
            hqd hqdVar = this.a;
            btd btdVar = new btd(hjaVar);
            Parcel R = hqdVar.R();
            awd.d(R, btdVar);
            hqdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", hqd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        bl6 bl6Var = c;
        j7f.e("Must be called from the main thread.");
        try {
            Log.i(bl6Var.a, bl6Var.d("End session for %s", this.b.getPackageName()));
            hqd hqdVar = this.a;
            Parcel R = hqdVar.R();
            int i = awd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            hqdVar.V(R, 6);
        } catch (RemoteException e) {
            bl6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", hqd.class.getSimpleName());
        }
    }

    public final af1 c() {
        j7f.e("Must be called from the main thread.");
        aia d = d();
        if (d != null && (d instanceof af1)) {
            return (af1) d;
        }
        return null;
    }

    public final aia d() {
        j7f.e("Must be called from the main thread.");
        try {
            hqd hqdVar = this.a;
            Parcel T = hqdVar.T(hqdVar.R(), 1);
            jr5 T2 = hz7.T(T.readStrongBinder());
            T.recycle();
            return (aia) hz7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", hqd.class.getSimpleName());
            return null;
        }
    }
}
