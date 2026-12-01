package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class io6 {
    public final qfd a;

    public io6(qfd qfdVar) {
        t1f.h(qfdVar);
        this.a = qfdVar;
    }

    public final void a(qr9 qr9Var) {
        try {
            vrf vrfVar = (vrf) this.a;
            Parcel R = vrfVar.R();
            yqd.c(R, (ao5) qr9Var.b);
            vrfVar.V(R, 18);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof io6)) {
            return false;
        }
        try {
            qfd qfdVar = this.a;
            qfd qfdVar2 = ((io6) obj).a;
            vrf vrfVar = (vrf) qfdVar;
            Parcel R = vrfVar.R();
            yqd.c(R, qfdVar2);
            Parcel Q = vrfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            p5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            vrf vrfVar = (vrf) this.a;
            Parcel Q = vrfVar.Q(vrfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            p5d.k(e);
            return 0;
        }
    }
}
