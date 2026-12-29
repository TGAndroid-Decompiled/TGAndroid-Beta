package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class et6 {
    public final nbg a;

    public et6(nbg nbgVar) {
        ryh.h(nbgVar);
        this.a = nbgVar;
    }

    public final void a(kq6 kq6Var) {
        try {
            lni lniVar = (lni) this.a;
            Parcel R = lniVar.R();
            smg.c(R, (pr5) kq6Var.b);
            lniVar.V(R, 18);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof et6)) {
            return false;
        }
        try {
            nbg nbgVar = this.a;
            nbg nbgVar2 = ((et6) obj).a;
            lni lniVar = (lni) nbgVar;
            Parcel R = lniVar.R();
            smg.c(R, nbgVar2);
            Parcel Q = lniVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i3g.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            lni lniVar = (lni) this.a;
            Parcel Q = lniVar.Q(lniVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0;
        }
    }
}
