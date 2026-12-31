package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class gi2 {
    public final r9i a;

    public gi2(r9i r9iVar) {
        z6i.h(r9iVar);
        this.a = r9iVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof gi2)) {
            return false;
        }
        try {
            r9i r9iVar = this.a;
            r9i r9iVar2 = ((gi2) obj).a;
            xzh xzhVar = (xzh) r9iVar;
            Parcel R = xzhVar.R();
            hug.c(R, r9iVar2);
            Parcel Q = xzhVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            scg.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            xzh xzhVar = (xzh) this.a;
            Parcel Q = xzhVar.Q(xzhVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            scg.j(e);
            return 0;
        }
    }
}
