package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ild extends c4 {
    public static final Parcelable.Creator<ild> CREATOR = new okd((byte) 11);
    public final long a;

    public ild(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ild) || this.a != ((ild) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o9f.s(parcel, r);
    }
}
