package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class os5 extends c4 {
    public static final Parcelable.Creator<os5> CREATOR = new w8e((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof os5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        u3f.s(parcel, u3f.r(parcel, 20293));
    }
}
