package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mid extends c4 {
    public static final Parcelable.Creator<mid> CREATOR = new shd((byte) 11);
    public final long a;

    public mid(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mid) || this.a != ((mid) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q6f.s(parcel, r);
    }
}
