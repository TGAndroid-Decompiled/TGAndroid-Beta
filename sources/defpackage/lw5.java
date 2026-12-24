package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lw5 extends c4 {
    public static final Parcelable.Creator<lw5> CREATOR = new uhe((byte) 0);

    public final boolean equals(Object obj) {
        if (this == obj || (obj instanceof lw5)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        vcf.s(parcel, vcf.r(parcel, 20293));
    }
}
