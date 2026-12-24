package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lyd extends c4 {
    public static final Parcelable.Creator<lyd> CREATOR = new sxd((byte) 11);
    public final long a;

    public lyd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lyd) || this.a != ((lyd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        umf.s(parcel, r);
    }
}
