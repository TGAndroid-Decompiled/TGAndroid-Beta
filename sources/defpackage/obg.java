package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class obg {
    public final df1 a;

    public obg(df1 df1Var) {
        this.a = df1Var;
    }

    public final void a() {
        df1 df1Var = this.a;
        ieg iegVar = df1Var.e;
        if (iegVar != null) {
            try {
                sj9 sj9Var = df1Var.j;
                if (sj9Var != null) {
                    sj9Var.u();
                }
                xdg xdgVar = (xdg) iegVar;
                Parcel R = xdgVar.R();
                int i = jmg.a;
                R.writeInt(0);
                xdgVar.V(R, 1);
            } catch (RemoteException e) {
                df1.m.a(e, "Unable to call %s on %s.", "onConnected", ieg.class.getSimpleName());
            }
            q8b q8bVar = df1Var.l;
            if (q8bVar != null) {
                vn2.O((vn2) q8bVar.b, new rni(new so8(3)));
            }
        }
    }
}
