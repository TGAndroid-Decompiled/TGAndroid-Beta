package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class io6 {
    public final ufd a;

    public io6(ufd ufdVar) {
        x1f.h(ufdVar);
        this.a = ufdVar;
    }

    public final void a(vr9 vr9Var) {
        try {
            zrf zrfVar = (zrf) this.a;
            Parcel R = zrfVar.R();
            crd.c(R, (ao5) vr9Var.b);
            zrfVar.V(R, 18);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof io6)) {
            return false;
        }
        try {
            ufd ufdVar = this.a;
            ufd ufdVar2 = ((io6) obj).a;
            zrf zrfVar = (zrf) ufdVar;
            Parcel R = zrfVar.R();
            crd.c(R, ufdVar2);
            Parcel Q = zrfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            u5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            zrf zrfVar = (zrf) this.a;
            Parcel Q = zrfVar.Q(zrfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0;
        }
    }
}
