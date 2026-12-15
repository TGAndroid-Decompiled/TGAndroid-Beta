package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aw5 extends c4 {
    public static final Parcelable.Creator<aw5> CREATOR = new jee((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof aw5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        o9f.s(parcel, o9f.r(parcel, 20293));
    }
}
