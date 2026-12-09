package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dv5 extends c4 {
    public static final Parcelable.Creator<dv5> CREATOR = new mce((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof dv5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        r7f.s(parcel, r7f.r(parcel, 20293));
    }
}
