package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ddd extends c4 {
    public static final Parcelable.Creator<ddd> CREATOR = new jcd((byte) 11);
    public final long a;

    public ddd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ddd) || this.a != ((ddd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        a1f.s(parcel, r);
    }
}
