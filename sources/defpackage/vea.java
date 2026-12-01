package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class vea {
    public static final oh6 c = new oh6("SessionManager", null);
    public final vkd a;
    public final Context b;

    public vea(vkd vkdVar, Context context) {
        this.a = vkdVar;
        this.b = context;
    }

    public final void a(wea weaVar) {
        t1f.e("Must be called from the main thread.");
        try {
            vkd vkdVar = this.a;
            qnd qndVar = new qnd(weaVar);
            Parcel R = vkdVar.R();
            pqd.d(R, qndVar);
            vkdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", vkd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        oh6 oh6Var = c;
        t1f.e("Must be called from the main thread.");
        try {
            Log.i(oh6Var.a, oh6Var.d("End session for %s", this.b.getPackageName()));
            vkd vkdVar = this.a;
            Parcel R = vkdVar.R();
            int i = pqd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            vkdVar.V(R, 6);
        } catch (RemoteException e) {
            oh6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", vkd.class.getSimpleName());
        }
    }

    public final ae1 c() {
        t1f.e("Must be called from the main thread.");
        pda d = d();
        if (d != null && (d instanceof ae1)) {
            return (ae1) d;
        }
        return null;
    }

    public final pda d() {
        t1f.e("Must be called from the main thread.");
        try {
            vkd vkdVar = this.a;
            Parcel T = vkdVar.T(vkdVar.R(), 1);
            ao5 T2 = fv7.T(T.readStrongBinder());
            T.recycle();
            return (pda) fv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", vkd.class.getSimpleName());
            return null;
        }
    }
}
