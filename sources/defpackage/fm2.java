package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class fm2 {
    public final c8h a;

    public fm2(c8h c8hVar) {
        g4h.h(c8hVar);
        this.a = c8hVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof fm2)) {
            return false;
        }
        try {
            c8h c8hVar = this.a;
            c8h c8hVar2 = ((fm2) obj).a;
            iyg iygVar = (iyg) c8hVar;
            Parcel R = iygVar.R();
            qsf.c(R, c8hVar2);
            Parcel Q = iygVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            yaf.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            iyg iygVar = (iyg) this.a;
            Parcel Q = iygVar.Q(iygVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0;
        }
    }
}
