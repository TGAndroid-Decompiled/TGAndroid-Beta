package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class djd extends c4 {
    public static final Parcelable.Creator<djd> CREATOR = new jid((byte) 11);
    public final long a;

    public djd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof djd) || this.a != ((djd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        i7f.s(parcel, r);
    }
}
