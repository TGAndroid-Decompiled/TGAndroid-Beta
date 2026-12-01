package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qpf extends c4 {
    public static final Parcelable.Creator<qpf> CREATOR = new fqf((byte) 5);
    public final boolean a;

    public qpf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qpf) && this.a == ((qpf) obj).a) {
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
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        y3f.s(parcel, r);
    }
}
