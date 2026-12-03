package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class bp6 {
    public final sgd a;

    public bp6(sgd sgdVar) {
        u2f.h(sgdVar);
        this.a = sgdVar;
    }

    public final void a(ks9 ks9Var) {
        try {
            ysf ysfVar = (ysf) this.a;
            Parcel R = ysfVar.R();
            bsd.c(R, (uo5) ks9Var.b);
            ysfVar.V(R, 18);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof bp6)) {
            return false;
        }
        try {
            sgd sgdVar = this.a;
            sgd sgdVar2 = ((bp6) obj).a;
            ysf ysfVar = (ysf) sgdVar;
            Parcel R = ysfVar.R();
            bsd.c(R, sgdVar2);
            Parcel Q = ysfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            g7d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            ysf ysfVar = (ysf) this.a;
            Parcel Q = ysfVar.Q(ysfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0;
        }
    }
}
