package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class bia {
    public static final ek6 c = new ek6("SessionManager", null);
    public final mod a;
    public final Context b;

    public bia(mod modVar, Context context) {
        this.a = modVar;
        this.b = context;
    }

    public final void a(cia ciaVar) {
        o5f.e("Must be called from the main thread.");
        try {
            mod modVar = this.a;
            grd grdVar = new grd(ciaVar);
            Parcel R = modVar.R();
            fud.d(R, grdVar);
            modVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", mod.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ek6 ek6Var = c;
        o5f.e("Must be called from the main thread.");
        try {
            Log.i(ek6Var.a, ek6Var.d("End session for %s", this.b.getPackageName()));
            mod modVar = this.a;
            Parcel R = modVar.R();
            int i = fud.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            modVar.V(R, 6);
        } catch (RemoteException e) {
            ek6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", mod.class.getSimpleName());
        }
    }

    public final xe1 c() {
        o5f.e("Must be called from the main thread.");
        vga d = d();
        if (d != null && (d instanceof xe1)) {
            return (xe1) d;
        }
        return null;
    }

    public final vga d() {
        o5f.e("Must be called from the main thread.");
        try {
            mod modVar = this.a;
            Parcel T = modVar.T(modVar.R(), 1);
            nq5 T2 = uy7.T(T.readStrongBinder());
            T.recycle();
            return (vga) uy7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", mod.class.getSimpleName());
            return null;
        }
    }
}
