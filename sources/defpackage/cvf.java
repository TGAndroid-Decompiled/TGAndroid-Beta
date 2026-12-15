package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cvf extends c4 {
    public static final Parcelable.Creator<cvf> CREATOR = new rvf((byte) 5);
    public final boolean a;

    public cvf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cvf) && this.a == ((cvf) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.a) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.s(parcel, r);
    }
}
