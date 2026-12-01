package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qs5 extends c4 {
    public static final Parcelable.Creator<qs5> CREATOR = new z8e((byte) 7);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof qs5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        x3f.s(parcel, x3f.r(parcel, 20293));
    }
}
