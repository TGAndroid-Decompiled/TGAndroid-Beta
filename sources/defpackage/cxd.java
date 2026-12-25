package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cxd extends c4 {
    public static final Parcelable.Creator<cxd> CREATOR = new jwd((byte) 11);
    public final long a;

    public cxd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cxd) || this.a != ((cxd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        nlf.s(parcel, r);
    }
}
