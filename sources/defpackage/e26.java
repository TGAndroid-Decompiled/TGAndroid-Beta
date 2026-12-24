package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class e26 extends c4 {
    public static final Parcelable.Creator<e26> CREATOR = new gre((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof e26)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        umf.s(parcel, umf.r(parcel, 20293));
    }
}
