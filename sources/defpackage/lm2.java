package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class lm2 {
    public final mnf a;

    public lm2(mnf mnfVar) {
        rjf.h(mnfVar);
        this.a = mnfVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof lm2)) {
            return false;
        }
        try {
            mnf mnfVar = this.a;
            mnf mnfVar2 = ((lm2) obj).a;
            tdf tdfVar = (tdf) mnfVar;
            Parcel R = tdfVar.R();
            a8e.c(R, mnfVar2);
            Parcel Q = tdfVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            pod.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            tdf tdfVar = (tdf) this.a;
            Parcel Q = tdfVar.Q(tdfVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            pod.k(e);
            return 0;
        }
    }
}
