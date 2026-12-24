package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class fla {
    public static final ql6 c = new ql6("SessionManager", null);
    public final ttd a;
    public final Context b;

    public fla(ttd ttdVar, Context context) {
        this.a = ttdVar;
        this.b = context;
    }

    public final void a(gla glaVar) {
        raf.e("Must be called from the main thread.");
        try {
            ttd ttdVar = this.a;
            owd owdVar = new owd(glaVar);
            Parcel R = ttdVar.R();
            ozd.d(R, owdVar);
            ttdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", ttd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ql6 ql6Var = c;
        raf.e("Must be called from the main thread.");
        try {
            Log.i(ql6Var.a, ql6Var.d("End session for %s", this.b.getPackageName()));
            ttd ttdVar = this.a;
            Parcel R = ttdVar.R();
            int i = ozd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            ttdVar.V(R, 6);
        } catch (RemoteException e) {
            ql6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", ttd.class.getSimpleName());
        }
    }

    public final we1 c() {
        raf.e("Must be called from the main thread.");
        zja d = d();
        if (d != null && (d instanceof we1)) {
            return (we1) d;
        }
        return null;
    }

    public final zja d() {
        raf.e("Must be called from the main thread.");
        try {
            ttd ttdVar = this.a;
            Parcel T = ttdVar.T(ttdVar.R(), 1);
            xr5 T2 = o08.T(T.readStrongBinder());
            T.recycle();
            return (zja) o08.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", ttd.class.getSimpleName());
            return null;
        }
    }
}
