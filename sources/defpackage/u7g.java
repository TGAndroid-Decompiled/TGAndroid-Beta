package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u7g extends c4 {
    public static final Parcelable.Creator<u7g> CREATOR = new j8g((byte) 5);
    public final boolean a;

    public u7g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof u7g) && this.a == ((u7g) obj).a) {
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
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.s(parcel, r);
    }
}
