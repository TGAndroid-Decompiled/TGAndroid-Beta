package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class at6 {
    public final nod a;

    public at6(nod nodVar) {
        saf.h(nodVar);
        this.a = nodVar;
    }

    public final void a(dl0 dl0Var) {
        nod nodVar = this.a;
        try {
            xr5 xr5Var = dl0Var.a;
            t0g t0gVar = (t0g) nodVar;
            Parcel R = t0gVar.R();
            xzd.c(R, xr5Var);
            t0gVar.V(R, 18);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof at6)) {
            return false;
        }
        try {
            nod nodVar = this.a;
            nod nodVar2 = ((at6) obj).a;
            t0g t0gVar = (t0g) nodVar;
            Parcel R = t0gVar.R();
            xzd.c(R, nodVar2);
            Parcel Q = t0gVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hed.f(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            t0g t0gVar = (t0g) this.a;
            Parcel Q = t0gVar.Q(t0gVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hed.f(e);
            return 0;
        }
    }
}
