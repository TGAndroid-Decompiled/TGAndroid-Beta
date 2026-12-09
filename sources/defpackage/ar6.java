package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ar6 {
    public final gjd a;

    public ar6(gjd gjdVar) {
        o5f.h(gjdVar);
        this.a = gjdVar;
    }

    public final void a(dl0 dl0Var) {
        gjd gjdVar = this.a;
        try {
            nq5 nq5Var = dl0Var.a;
            nvf nvfVar = (nvf) gjdVar;
            Parcel R = nvfVar.R();
            oud.c(R, nq5Var);
            nvfVar.V(R, 18);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof ar6)) {
            return false;
        }
        try {
            gjd gjdVar = this.a;
            gjd gjdVar2 = ((ar6) obj).a;
            nvf nvfVar = (nvf) gjdVar;
            Parcel R = nvfVar.R();
            oud.c(R, gjdVar2);
            Parcel Q = nvfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            c9d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            nvf nvfVar = (nvf) this.a;
            Parcel Q = nvfVar.Q(nvfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            c9d.j(e);
            return 0;
        }
    }
}
