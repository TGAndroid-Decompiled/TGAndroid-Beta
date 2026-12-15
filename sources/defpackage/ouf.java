package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ouf extends c4 {
    public static final Parcelable.Creator<ouf> CREATOR = new dvf((byte) 5);
    public final boolean a;

    public ouf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ouf) && this.a == ((ouf) obj).a) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9f.s(parcel, r);
    }
}
