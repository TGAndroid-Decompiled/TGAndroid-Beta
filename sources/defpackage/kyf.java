package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kyf extends c4 {
    public static final Parcelable.Creator<kyf> CREATOR = new zyf((byte) 5);
    public final boolean a;

    public kyf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kyf) && this.a == ((kyf) obj).a) {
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
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.s(parcel, r);
    }
}
