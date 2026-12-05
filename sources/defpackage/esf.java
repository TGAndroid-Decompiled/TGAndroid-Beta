package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class esf extends c4 {
    public static final Parcelable.Creator<esf> CREATOR = new tsf((byte) 5);
    public final boolean a;

    public esf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof esf) && this.a == ((esf) obj).a) {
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
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.s(parcel, r);
    }
}
