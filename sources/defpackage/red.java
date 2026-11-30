package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class red {
    public final od1 a;

    public red(od1 od1Var) {
        this.a = od1Var;
    }

    public final void a() {
        od1 od1Var = this.a;
        nhd nhdVar = od1Var.e;
        if (nhdVar != null) {
            try {
                kd9 kd9Var = od1Var.j;
                if (kd9Var != null) {
                    kd9Var.u();
                }
                chd chdVar = (chd) nhdVar;
                Parcel R = chdVar.R();
                int i = ppd.a;
                R.writeInt(0);
                chdVar.V(R, 1);
            } catch (RemoteException e) {
                od1.m.a(e, "Unable to call %s on %s.", "onConnected", nhd.class.getSimpleName());
            }
            a8e a8eVar = od1Var.l;
            if (a8eVar != null) {
                km2.K((km2) a8eVar.b, new crf(new zh8(3)));
            }
        }
    }
}
