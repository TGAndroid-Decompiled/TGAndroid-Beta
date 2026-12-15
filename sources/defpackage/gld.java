package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gld extends c4 {
    public static final Parcelable.Creator<gld> CREATOR = new mkd((byte) 11);
    public final long a;

    public gld(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gld) || this.a != ((gld) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        m9f.s(parcel, r);
    }
}
