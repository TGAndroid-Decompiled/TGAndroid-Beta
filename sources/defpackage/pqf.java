package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pqf extends c4 {
    public static final Parcelable.Creator<pqf> CREATOR = new erf((byte) 5);
    public final boolean a;

    public pqf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pqf) && this.a == ((pqf) obj).a) {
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
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        v4f.s(parcel, r);
    }
}
