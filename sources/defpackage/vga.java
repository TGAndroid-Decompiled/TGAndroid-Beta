package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class vga {
    public static final ui6 c = new ui6("SessionManager", null);
    public final ond a;
    public final Context b;

    public vga(ond ondVar, Context context) {
        this.a = ondVar;
        this.b = context;
    }

    public final void a(wga wgaVar) {
        n4f.e("Must be called from the main thread.");
        try {
            ond ondVar = this.a;
            jqd jqdVar = new jqd(wgaVar);
            Parcel R = ondVar.R();
            itd.d(R, jqdVar);
            ondVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", ond.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ui6 ui6Var = c;
        n4f.e("Must be called from the main thread.");
        try {
            Log.i(ui6Var.a, ui6Var.d("End session for %s", this.b.getPackageName()));
            ond ondVar = this.a;
            Parcel R = ondVar.R();
            int i = itd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            ondVar.V(R, 6);
        } catch (RemoteException e) {
            ui6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", ond.class.getSimpleName());
        }
    }

    public final ne1 c() {
        n4f.e("Must be called from the main thread.");
        pfa d = d();
        if (d != null && (d instanceof ne1)) {
            return (ne1) d;
        }
        return null;
    }

    public final pfa d() {
        n4f.e("Must be called from the main thread.");
        try {
            ond ondVar = this.a;
            Parcel T = ondVar.T(ondVar.R(), 1);
            dp5 T2 = ix7.T(T.readStrongBinder());
            T.recycle();
            return (pfa) ix7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", ond.class.getSimpleName());
            return null;
        }
    }
}
