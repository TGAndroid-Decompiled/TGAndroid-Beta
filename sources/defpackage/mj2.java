package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class mj2 {
    public final f9f a;

    public mj2(f9f f9fVar) {
        n4f.h(f9fVar);
        this.a = f9fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof mj2)) {
            return false;
        }
        try {
            f9f f9fVar = this.a;
            f9f f9fVar2 = ((mj2) obj).a;
            mze mzeVar = (mze) f9fVar;
            Parcel R = mzeVar.R();
            rtd.c(R, f9fVar2);
            Parcel Q = mzeVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            b8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            mze mzeVar = (mze) this.a;
            Parcel Q = mzeVar.Q(mzeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0;
        }
    }
}
