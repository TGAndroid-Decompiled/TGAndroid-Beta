package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bz6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ek6 e = new ek6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<bz6> CREATOR = new eud((byte) 1);

    public bz6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz6)) {
            return false;
        }
        bz6 bz6Var = (bz6) obj;
        if (this.a == bz6Var.a && this.b == bz6Var.b && this.c == bz6Var.c && this.d == bz6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        r7f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.s(parcel, r);
    }
}
