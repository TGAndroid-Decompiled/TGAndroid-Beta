package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cv5 extends c4 {
    public static final Parcelable.Creator<cv5> CREATOR = new mce((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof cv5)) {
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
