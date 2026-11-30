package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nof extends c4 {
    public static final Parcelable.Creator<nof> CREATOR = new cpf((byte) 5);
    public final boolean a;

    public nof(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nof) && this.a == ((nof) obj).a) {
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
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.s(parcel, r);
    }
}
