package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sod extends c4 {
    public static final Parcelable.Creator<sod> CREATOR = new ynd((byte) 11);
    public final long a;

    public sod(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sod) || this.a != ((sod) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        vcf.s(parcel, r);
    }
}
