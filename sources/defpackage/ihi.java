package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ihi extends c4 {
    public static final Parcelable.Creator<ihi> CREATOR = new xhi((byte) 5);
    public final boolean a;

    public ihi(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ihi) && this.a == ((ihi) obj).a) {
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
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        wwh.s(parcel, r);
    }
}
