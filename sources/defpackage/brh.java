package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class brh extends c4 {
    public static final Parcelable.Creator<brh> CREATOR = new qrh((byte) 5);
    public final boolean a;

    public brh(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof brh) && this.a == ((brh) obj).a) {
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
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.s(parcel, r);
    }
}
