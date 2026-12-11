package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vsf extends c4 {
    public static final Parcelable.Creator<vsf> CREATOR = new ktf((byte) 5);
    public final boolean a;

    public vsf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vsf) && this.a == ((vsf) obj).a) {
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
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.s(parcel, r);
    }
}
