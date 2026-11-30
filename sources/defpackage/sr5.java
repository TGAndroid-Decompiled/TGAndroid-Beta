package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sr5 extends c4 {
    public static final Parcelable.Creator<sr5> CREATOR = new w7e((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof sr5)) {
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
