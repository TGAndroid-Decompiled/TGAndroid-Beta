package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cv5 extends c4 {
    public static final Parcelable.Creator<cv5> CREATOR = new fce((byte) 7);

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
        i7f.s(parcel, i7f.r(parcel, 20293));
    }
}
