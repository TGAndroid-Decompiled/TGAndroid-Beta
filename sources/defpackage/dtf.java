package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dtf extends c4 {
    public static final Parcelable.Creator<dtf> CREATOR = new stf((byte) 5);
    public final boolean a;

    public dtf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dtf) && this.a == ((dtf) obj).a) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.s(parcel, r);
    }
}
