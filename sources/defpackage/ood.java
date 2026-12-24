package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ood {
    public final we1 a;

    public ood(we1 we1Var) {
        this.a = we1Var;
    }

    public final void a() {
        we1 we1Var = this.a;
        krd krdVar = we1Var.e;
        if (krdVar != null) {
            try {
                sk9 sk9Var = we1Var.j;
                if (sk9Var != null) {
                    sk9Var.u();
                }
                zqd zqdVar = (zqd) krdVar;
                Parcel R = zqdVar.R();
                int i = ozd.a;
                R.writeInt(0);
                zqdVar.V(R, 1);
            } catch (RemoteException e) {
                we1.m.a(e, "Unable to call %s on %s.", "onConnected", krd.class.getSimpleName());
            }
            rdd rddVar = we1Var.l;
            if (rddVar != null) {
                ko2.J((ko2) rddVar.b, new z0g(new cp8(3)));
            }
        }
    }
}
