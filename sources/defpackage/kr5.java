package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kr5 extends c4 {
    public static final Parcelable.Creator<kr5> CREATOR = new q6e((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof kr5)) {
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
