package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l6g extends c4 {
    public static final Parcelable.Creator<l6g> CREATOR = new a7g((byte) 5);
    public final boolean a;

    public l6g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof l6g) && this.a == ((l6g) obj).a) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.s(parcel, r);
    }
}
