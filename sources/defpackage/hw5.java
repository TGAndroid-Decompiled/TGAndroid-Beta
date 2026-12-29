package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hw5 extends c4 {
    public static final Parcelable.Creator<hw5> CREATOR = new o4h((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof hw5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        n0i.s(parcel, n0i.r(parcel, 20293));
    }
}
