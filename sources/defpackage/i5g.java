package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i5g extends c4 {
    public static final Parcelable.Creator<i5g> CREATOR = new x5g((byte) 5);
    public final boolean a;

    public i5g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i5g) && this.a == ((i5g) obj).a) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.s(parcel, r);
    }
}
