package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ksf extends c4 {
    public static final Parcelable.Creator<ksf> CREATOR = new zsf((byte) 5);
    public final boolean a;

    public ksf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ksf) && this.a == ((ksf) obj).a) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.s(parcel, r);
    }
}
