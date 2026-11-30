package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class im6 {
    public final ycd a;

    public im6(ycd ycdVar) {
        vye.h(ycdVar);
        this.a = ycdVar;
    }

    public final void a(kp9 kp9Var) {
        try {
            epf epfVar = (epf) this.a;
            Parcel R = epfVar.R();
            god.c(R, (zl5) kp9Var.b);
            epfVar.V(R, 18);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof im6)) {
            return false;
        }
        try {
            ycd ycdVar = this.a;
            ycd ycdVar2 = ((im6) obj).a;
            epf epfVar = (epf) ycdVar;
            Parcel R = epfVar.R();
            god.c(R, ycdVar2);
            Parcel Q = epfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            m6d.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            epf epfVar = (epf) this.a;
            Parcel Q = epfVar.Q(epfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            m6d.i(e);
            return 0;
        }
    }
}
