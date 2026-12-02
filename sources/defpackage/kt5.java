package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kt5 extends c4 {
    public static final Parcelable.Creator<kt5> CREATOR = new z9e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof kt5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        w4f.s(parcel, w4f.r(parcel, 20293));
    }
}
