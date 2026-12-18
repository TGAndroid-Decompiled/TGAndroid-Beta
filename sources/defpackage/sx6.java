package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class sx6 {
    public final svd a;

    public sx6(svd svdVar) {
        mif.h(svdVar);
        this.a = svdVar;
    }

    public final void a(pl0 pl0Var) {
        svd svdVar = this.a;
        try {
            ew5 ew5Var = pl0Var.a;
            r7g r7gVar = (r7g) svdVar;
            Parcel R = r7gVar.R();
            u6e.c(R, ew5Var);
            r7gVar.V(R, 18);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof sx6)) {
            return false;
        }
        try {
            svd svdVar = this.a;
            svd svdVar2 = ((sx6) obj).a;
            r7g r7gVar = (r7g) svdVar;
            Parcel R = r7gVar.R();
            u6e.c(R, svdVar2);
            Parcel Q = r7gVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hpd.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            r7g r7gVar = (r7g) this.a;
            Parcel Q = r7gVar.Q(r7gVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0;
        }
    }
}
