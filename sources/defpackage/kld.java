package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kld extends c4 {
    public static final Parcelable.Creator<kld> CREATOR = new qkd((byte) 11);
    public final long a;

    public kld(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kld) || this.a != ((kld) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q9f.s(parcel, r);
    }
}
