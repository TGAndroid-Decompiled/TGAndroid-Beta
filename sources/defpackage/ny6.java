package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ny6 {
    public final xwd a;

    public ny6(xwd xwdVar) {
        rjf.h(xwdVar);
        this.a = xwdVar;
    }

    public final void a(pm0 pm0Var) {
        xwd xwdVar = this.a;
        try {
            hx5 hx5Var = pm0Var.a;
            u8g u8gVar = (u8g) xwdVar;
            Parcel R = u8gVar.R();
            a8e.c(R, hx5Var);
            u8gVar.V(R, 18);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof ny6)) {
            return false;
        }
        try {
            xwd xwdVar = this.a;
            xwd xwdVar2 = ((ny6) obj).a;
            u8g u8gVar = (u8g) xwdVar;
            Parcel R = u8gVar.R();
            a8e.c(R, xwdVar2);
            Parcel Q = u8gVar.Q(R, 16);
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
            u8g u8gVar = (u8g) this.a;
            Parcel Q = u8gVar.Q(u8gVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            pod.k(e);
            return 0;
        }
    }
}
