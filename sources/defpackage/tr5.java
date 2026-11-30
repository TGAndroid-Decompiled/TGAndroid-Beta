package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tr5 extends c4 {
    public static final Parcelable.Creator<tr5> CREATOR = new w7e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof tr5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        u2f.s(parcel, u2f.r(parcel, 20293));
    }
}
