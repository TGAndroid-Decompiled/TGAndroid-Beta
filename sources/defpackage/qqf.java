package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qqf extends c4 {
    public static final Parcelable.Creator<qqf> CREATOR = new frf((byte) 5);
    public final boolean a;

    public qqf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qqf) && this.a == ((qqf) obj).a) {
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
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.s(parcel, r);
    }
}
