package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class cz6 {
    public final gyd a;

    public cz6(gyd gydVar) {
        zkf.h(gydVar);
        this.a = gydVar;
    }

    public final void a(pm0 pm0Var) {
        gyd gydVar = this.a;
        try {
            lx5 lx5Var = pm0Var.a;
            dag dagVar = (dag) gydVar;
            Parcel R = dagVar.R();
            j9e.c(R, lx5Var);
            dagVar.V(R, 18);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof cz6)) {
            return false;
        }
        try {
            gyd gydVar = this.a;
            gyd gydVar2 = ((cz6) obj).a;
            dag dagVar = (dag) gydVar;
            Parcel R = dagVar.R();
            j9e.c(R, gydVar2);
            Parcel Q = dagVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            uod.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            dag dagVar = (dag) this.a;
            Parcel Q = dagVar.Q(dagVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            uod.k(e);
            return 0;
        }
    }
}
