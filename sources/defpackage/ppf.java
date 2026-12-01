package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ppf extends c4 {
    public static final Parcelable.Creator<ppf> CREATOR = new eqf((byte) 5);
    public final boolean a;

    public ppf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ppf) && this.a == ((ppf) obj).a) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.s(parcel, r);
    }
}
