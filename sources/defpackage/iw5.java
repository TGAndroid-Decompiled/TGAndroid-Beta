package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iw5 extends c4 {
    public static final Parcelable.Creator<iw5> CREATOR = new o4h((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof iw5)) {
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
