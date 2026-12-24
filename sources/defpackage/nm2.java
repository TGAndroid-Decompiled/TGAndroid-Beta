package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class nm2 {
    public final vof a;

    public nm2(vof vofVar) {
        zkf.h(vofVar);
        this.a = vofVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof nm2)) {
            return false;
        }
        try {
            vof vofVar = this.a;
            vof vofVar2 = ((nm2) obj).a;
            cff cffVar = (cff) vofVar;
            Parcel R = cffVar.R();
            j9e.c(R, vofVar2);
            Parcel Q = cffVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            uod.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            cff cffVar = (cff) this.a;
            Parcel Q = cffVar.Q(cffVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            uod.k(e);
            return 0;
        }
    }
}
