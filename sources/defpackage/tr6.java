package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class tr6 {
    public final skd a;

    public tr6(skd skdVar) {
        z6f.h(skdVar);
        this.a = skdVar;
    }

    public final void a(el0 el0Var) {
        skd skdVar = this.a;
        try {
            hr5 hr5Var = el0Var.a;
            xwf xwfVar = (xwf) skdVar;
            Parcel R = xwfVar.R();
            zvd.c(R, hr5Var);
            xwfVar.V(R, 18);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof tr6)) {
            return false;
        }
        try {
            skd skdVar = this.a;
            skd skdVar2 = ((tr6) obj).a;
            xwf xwfVar = (xwf) skdVar;
            Parcel R = xwfVar.R();
            zvd.c(R, skdVar2);
            Parcel Q = xwfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            oad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            xwf xwfVar = (xwf) this.a;
            Parcel Q = xwfVar.Q(xwfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            oad.g(e);
            return 0;
        }
    }
}
