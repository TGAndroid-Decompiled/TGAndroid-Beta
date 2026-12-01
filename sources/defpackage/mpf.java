package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mpf extends c4 {
    public static final Parcelable.Creator<mpf> CREATOR = new bqf((byte) 5);
    public final boolean a;

    public mpf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mpf) && this.a == ((mpf) obj).a) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.s(parcel, r);
    }
}
