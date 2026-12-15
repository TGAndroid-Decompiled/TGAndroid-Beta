package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cw5 extends c4 {
    public static final Parcelable.Creator<cw5> CREATOR = new lee((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof cw5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        q9f.s(parcel, q9f.r(parcel, 20293));
    }
}
