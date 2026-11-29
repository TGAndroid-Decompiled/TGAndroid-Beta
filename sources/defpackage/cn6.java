package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class cn6 {
    public final kdd a;

    public cn6(kdd kddVar) {
        hze.h(kddVar);
        this.a = kddVar;
    }

    public final void a(tp9 tp9Var) {
        try {
            qpf qpfVar = (qpf) this.a;
            Parcel R = qpfVar.R();
            sod.c(R, (um5) tp9Var.b);
            qpfVar.V(R, 18);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof cn6)) {
            return false;
        }
        try {
            kdd kddVar = this.a;
            kdd kddVar2 = ((cn6) obj).a;
            qpf qpfVar = (qpf) kddVar;
            Parcel R = qpfVar.R();
            sod.c(R, kddVar2);
            Parcel Q = qpfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            w3d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            qpf qpfVar = (qpf) this.a;
            Parcel Q = qpfVar.Q(qpfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0;
        }
    }
}
