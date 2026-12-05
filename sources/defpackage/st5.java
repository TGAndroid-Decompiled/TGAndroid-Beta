package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class st5 extends c4 {
    public static final Parcelable.Creator<st5> CREATOR = new obe((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof st5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        q6f.s(parcel, q6f.r(parcel, 20293));
    }
}
