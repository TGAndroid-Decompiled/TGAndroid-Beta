package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class rj2 {
    public final jyh a;

    public rj2(jyh jyhVar) {
        dvh.h(jyhVar);
        this.a = jyhVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof rj2)) {
            return false;
        }
        try {
            jyh jyhVar = this.a;
            jyh jyhVar2 = ((rj2) obj).a;
            poh pohVar = (poh) jyhVar;
            Parcel R = pohVar.R();
            yig.c(R, jyhVar2);
            Parcel Q = pohVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i1g.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            poh pohVar = (poh) this.a;
            Parcel Q = pohVar.Q(pohVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i1g.i(e);
            return 0;
        }
    }
}
