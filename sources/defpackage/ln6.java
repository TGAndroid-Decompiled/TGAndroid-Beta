package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ln6 {
    public final qed a;

    public ln6(qed qedVar) {
        r0f.h(qedVar);
        this.a = qedVar;
    }

    public final void a(rq9 rq9Var) {
        try {
            wqf wqfVar = (wqf) this.a;
            Parcel R = wqfVar.R();
            ypd.c(R, (dn5) rq9Var.b);
            wqfVar.V(R, 18);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof ln6)) {
            return false;
        }
        try {
            qed qedVar = this.a;
            qed qedVar2 = ((ln6) obj).a;
            wqf wqfVar = (wqf) qedVar;
            Parcel R = wqfVar.R();
            ypd.c(R, qedVar2);
            Parcel Q = wqfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            p4d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            wqf wqfVar = (wqf) this.a;
            Parcel Q = wqfVar.Q(wqfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0;
        }
    }
}
