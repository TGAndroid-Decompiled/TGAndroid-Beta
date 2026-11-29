package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pdd extends c4 {
    public static final Parcelable.Creator<pdd> CREATOR = new vcd((byte) 11);
    public final long a;

    public pdd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pdd) || this.a != ((pdd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m1f.s(parcel, r);
    }
}
