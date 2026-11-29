package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ej2 {
    public final i4f a;

    public ej2(i4f i4fVar) {
        hze.h(i4fVar);
        this.a = i4fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof ej2)) {
            return false;
        }
        try {
            i4f i4fVar = this.a;
            i4f i4fVar2 = ((ej2) obj).a;
            oue oueVar = (oue) i4fVar;
            Parcel R = oueVar.R();
            sod.c(R, i4fVar2);
            Parcel Q = oueVar.Q(R, 17);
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
            oue oueVar = (oue) this.a;
            Parcel Q = oueVar.Q(oueVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            w3d.k(e);
            return 0;
        }
    }
}
