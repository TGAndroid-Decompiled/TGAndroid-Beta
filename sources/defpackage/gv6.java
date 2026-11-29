package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gv6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final hg6 e = new hg6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<gv6> CREATOR = new iod((byte) 1);

    public gv6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv6)) {
            return false;
        }
        gv6 gv6Var = (gv6) obj;
        if (this.a == gv6Var.a && this.b == gv6Var.b && this.c == gv6Var.c && this.d == gv6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        m1f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.s(parcel, r);
    }
}
