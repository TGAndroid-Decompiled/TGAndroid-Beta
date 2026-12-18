package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class kl2 {
    public final imf a;

    public kl2(imf imfVar) {
        mif.h(imfVar);
        this.a = imfVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof kl2)) {
            return false;
        }
        try {
            imf imfVar = this.a;
            imf imfVar2 = ((kl2) obj).a;
            pcf pcfVar = (pcf) imfVar;
            Parcel R = pcfVar.R();
            u6e.c(R, imfVar2);
            Parcel Q = pcfVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hpd.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            pcf pcfVar = (pcf) this.a;
            Parcel Q = pcfVar.Q(pcfVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0;
        }
    }
}
