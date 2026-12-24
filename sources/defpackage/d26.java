package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d26 extends c4 {
    public static final Parcelable.Creator<d26> CREATOR = new gre((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof d26)) {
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
