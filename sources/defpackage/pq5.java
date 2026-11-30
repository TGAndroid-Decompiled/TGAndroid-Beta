package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pq5 extends c4 {
    public static final Parcelable.Creator<pq5> CREATOR = new d6e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof pq5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        a1f.s(parcel, a1f.r(parcel, 20293));
    }
}
