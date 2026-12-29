package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class sj2 {
    public final c2i a;

    public sj2(c2i c2iVar) {
        ryh.h(c2iVar);
        this.a = c2iVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof sj2)) {
            return false;
        }
        try {
            c2i c2iVar = this.a;
            c2i c2iVar2 = ((sj2) obj).a;
            jsh jshVar = (jsh) c2iVar;
            Parcel R = jshVar.R();
            smg.c(R, c2iVar2);
            Parcel Q = jshVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i3g.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            jsh jshVar = (jsh) this.a;
            Parcel Q = jshVar.Q(jshVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0;
        }
    }
}
