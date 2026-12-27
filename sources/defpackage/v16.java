package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v16 extends c4 {
    public static final Parcelable.Creator<v16> CREATOR = new mag((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof v16)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        g6h.s(parcel, g6h.r(parcel, 20293));
    }
}
