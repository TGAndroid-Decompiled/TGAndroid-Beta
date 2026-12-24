package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class hk2 {
    public final lff a;

    public hk2(lff lffVar) {
        saf.h(lffVar);
        this.a = lffVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            lff lffVar = this.a;
            lff lffVar2 = ((hk2) obj).a;
            r5f r5fVar = (r5f) lffVar;
            Parcel R = r5fVar.R();
            xzd.c(R, lffVar2);
            Parcel Q = r5fVar.Q(R, 17);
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
            r5f r5fVar = (r5f) this.a;
            Parcel Q = r5fVar.Q(r5fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hed.f(e);
            return 0;
        }
    }
}
