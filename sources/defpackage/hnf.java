package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hnf extends c4 {
    public static final Parcelable.Creator<hnf> CREATOR = new wnf((byte) 5);
    public final boolean a;

    public hnf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hnf) && this.a == ((hnf) obj).a) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.s(parcel, r);
    }
}
