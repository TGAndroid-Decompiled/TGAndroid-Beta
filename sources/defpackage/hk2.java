package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class hk2 {
    public final kff a;

    public hk2(kff kffVar) {
        raf.h(kffVar);
        this.a = kffVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof hk2)) {
            return false;
        }
        try {
            kff kffVar = this.a;
            kff kffVar2 = ((hk2) obj).a;
            q5f q5fVar = (q5f) kffVar;
            Parcel R = q5fVar.R();
            xzd.c(R, kffVar2);
            Parcel Q = q5fVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hed.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            q5f q5fVar = (q5f) this.a;
            Parcel Q = q5fVar.Q(q5fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hed.g(e);
            return 0;
        }
    }
}
