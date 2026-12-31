package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nsi extends e4 {
    public static final Parcelable.Creator<nsi> CREATOR = new cti((byte) 5);
    public final boolean a;

    public nsi(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nsi) && this.a == ((nsi) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.a) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.s(parcel, r);
    }
}
