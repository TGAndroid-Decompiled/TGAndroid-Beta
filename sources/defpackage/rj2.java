package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class rj2 {
    public final k9f a;

    public rj2(k9f k9fVar) {
        r4f.h(k9fVar);
        this.a = k9fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof rj2)) {
            return false;
        }
        try {
            k9f k9fVar = this.a;
            k9f k9fVar2 = ((rj2) obj).a;
            qze qzeVar = (qze) k9fVar;
            Parcel R = qzeVar.R();
            wtd.c(R, k9fVar2);
            Parcel Q = qzeVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            qze qzeVar = (qze) this.a;
            Parcel Q = qzeVar.Q(qzeVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i8d.j(e);
            return 0;
        }
    }
}
