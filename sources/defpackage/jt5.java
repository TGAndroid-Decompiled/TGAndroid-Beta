package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jt5 extends c4 {
    public static final Parcelable.Creator<jt5> CREATOR = new y9e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof jt5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        v4f.s(parcel, v4f.r(parcel, 20293));
    }
}
