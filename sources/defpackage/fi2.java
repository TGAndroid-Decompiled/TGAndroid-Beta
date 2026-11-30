package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class fi2 {
    public final w3f a;

    public fi2(w3f w3fVar) {
        vye.h(w3fVar);
        this.a = w3fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof fi2)) {
            return false;
        }
        try {
            w3f w3fVar = this.a;
            w3f w3fVar2 = ((fi2) obj).a;
            cue cueVar = (cue) w3fVar;
            Parcel R = cueVar.R();
            god.c(R, w3fVar2);
            Parcel Q = cueVar.Q(R, 17);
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
            cue cueVar = (cue) this.a;
            Parcel Q = cueVar.Q(cueVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            m6d.i(e);
            return 0;
        }
    }
}
