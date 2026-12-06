package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sid extends c4 {
    public static final Parcelable.Creator<sid> CREATOR = new yhd((byte) 11);
    public final long a;

    public sid(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sid) || this.a != ((sid) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u6f.s(parcel, r);
    }
}
