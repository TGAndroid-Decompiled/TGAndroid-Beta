package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class np6 {
    public final hid a;

    public np6(hid hidVar) {
        n4f.h(hidVar);
        this.a = hidVar;
    }

    public final void a(qt9 qt9Var) {
        try {
            ouf oufVar = (ouf) this.a;
            Parcel R = oufVar.R();
            rtd.c(R, (dp5) qt9Var.b);
            oufVar.V(R, 18);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof np6)) {
            return false;
        }
        try {
            hid hidVar = this.a;
            hid hidVar2 = ((np6) obj).a;
            ouf oufVar = (ouf) hidVar;
            Parcel R = oufVar.R();
            rtd.c(R, hidVar2);
            Parcel Q = oufVar.Q(R, 16);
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
            ouf oufVar = (ouf) this.a;
            Parcel Q = oufVar.Q(oufVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0;
        }
    }
}
