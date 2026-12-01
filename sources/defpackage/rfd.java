package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class rfd {
    public final ae1 a;

    public rfd(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        nid nidVar = ae1Var.e;
        if (nidVar != null) {
            try {
                le9 le9Var = ae1Var.j;
                if (le9Var != null) {
                    le9Var.u();
                }
                cid cidVar = (cid) nidVar;
                Parcel R = cidVar.R();
                int i = pqd.a;
                R.writeInt(0);
                cidVar.V(R, 1);
            } catch (RemoteException e) {
                ae1.m.a(e, "Unable to call %s on %s.", "onConnected", nid.class.getSimpleName());
            }
            ksd ksdVar = ae1Var.l;
            if (ksdVar != null) {
                dn2.L((dn2) ksdVar.b, new bsf(new bj8(3)));
            }
        }
    }
}
