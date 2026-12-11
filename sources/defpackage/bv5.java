package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bv5 extends c4 {
    public static final Parcelable.Creator<bv5> CREATOR = new fce((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof bv5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        i7f.s(parcel, i7f.r(parcel, 20293));
    }
}
