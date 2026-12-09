package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class vj2 {
    public final eaf a;

    public vj2(eaf eafVar) {
        o5f.h(eafVar);
        this.a = eafVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof vj2)) {
            return false;
        }
        try {
            eaf eafVar = this.a;
            eaf eafVar2 = ((vj2) obj).a;
            k0f k0fVar = (k0f) eafVar;
            Parcel R = k0fVar.R();
            oud.c(R, eafVar2);
            Parcel Q = k0fVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            c9d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            k0f k0fVar = (k0f) this.a;
            Parcel Q = k0fVar.Q(k0fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            c9d.j(e);
            return 0;
        }
    }
}
