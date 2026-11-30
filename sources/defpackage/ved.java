package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ved extends c4 {
    public static final Parcelable.Creator<ved> CREATOR = new bed((byte) 11);
    public final long a;

    public ved(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ved) || this.a != ((ved) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u2f.s(parcel, r);
    }
}
