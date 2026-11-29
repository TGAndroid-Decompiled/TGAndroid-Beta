package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lr5 extends c4 {
    public static final Parcelable.Creator<lr5> CREATOR = new q6e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof lr5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        m1f.s(parcel, m1f.r(parcel, 20293));
    }
}
