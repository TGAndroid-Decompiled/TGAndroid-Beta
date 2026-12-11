package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class vj2 {
    public final v9f a;

    public vj2(v9f v9fVar) {
        f5f.h(v9fVar);
        this.a = v9fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof vj2)) {
            return false;
        }
        try {
            v9f v9fVar = this.a;
            v9f v9fVar2 = ((vj2) obj).a;
            b0f b0fVar = (b0f) v9fVar;
            Parcel R = b0fVar.R();
            iud.c(R, v9fVar2);
            Parcel Q = b0fVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            t8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            b0f b0fVar = (b0f) this.a;
            Parcel Q = b0fVar.Q(b0fVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            t8d.j(e);
            return 0;
        }
    }
}
