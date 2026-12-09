package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ljd extends c4 {
    public static final Parcelable.Creator<ljd> CREATOR = new rid((byte) 11);
    public final long a;

    public ljd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ljd) || this.a != ((ljd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        r7f.s(parcel, r);
    }
}
