package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class tp6 {
    public final nid a;

    public tp6(nid nidVar) {
        r4f.h(nidVar);
        this.a = nidVar;
    }

    public final void a(yk0 yk0Var) {
        nid nidVar = this.a;
        try {
            jp5 jp5Var = yk0Var.a;
            uuf uufVar = (uuf) nidVar;
            Parcel R = uufVar.R();
            wtd.c(R, jp5Var);
            uufVar.V(R, 18);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof tp6)) {
            return false;
        }
        try {
            nid nidVar = this.a;
            nid nidVar2 = ((tp6) obj).a;
            uuf uufVar = (uuf) nidVar;
            Parcel R = uufVar.R();
            wtd.c(R, nidVar2);
            Parcel Q = uufVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            uuf uufVar = (uuf) this.a;
            Parcel Q = uufVar.Q(uufVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i8d.j(e);
            return 0;
        }
    }
}
