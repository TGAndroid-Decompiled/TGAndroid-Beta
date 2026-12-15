package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class jja {
    public static final el6 c = new el6("SessionManager", null);
    public final lqd a;
    public final Context b;

    public jja(lqd lqdVar, Context context) {
        this.a = lqdVar;
        this.b = context;
    }

    public final void a(kja kjaVar) {
        n7f.e("Must be called from the main thread.");
        try {
            lqd lqdVar = this.a;
            ftd ftdVar = new ftd(kjaVar);
            Parcel R = lqdVar.R();
            ewd.d(R, ftdVar);
            lqdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", lqd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        el6 el6Var = c;
        n7f.e("Must be called from the main thread.");
        try {
            Log.i(el6Var.a, el6Var.d("End session for %s", this.b.getPackageName()));
            lqd lqdVar = this.a;
            Parcel R = lqdVar.R();
            int i = ewd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            lqdVar.V(R, 6);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", lqd.class.getSimpleName());
        }
    }

    public final af1 c() {
        n7f.e("Must be called from the main thread.");
        dia d = d();
        if (d != null && (d instanceof af1)) {
            return (af1) d;
        }
        return null;
    }

    public final dia d() {
        n7f.e("Must be called from the main thread.");
        try {
            lqd lqdVar = this.a;
            Parcel T = lqdVar.T(lqdVar.R(), 1);
            mr5 T2 = kz7.T(T.readStrongBinder());
            T.recycle();
            return (dia) kz7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", lqd.class.getSimpleName());
            return null;
        }
    }
}
