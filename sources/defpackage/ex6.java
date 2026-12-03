package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ex6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ii6 e = new ii6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<ex6> CREATOR = new rrd((byte) 1);

    public ex6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex6)) {
            return false;
        }
        ex6 ex6Var = (ex6) obj;
        if (this.a == ex6Var.a && this.b == ex6Var.b && this.c == ex6Var.c && this.d == ex6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        v4f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        v4f.s(parcel, r);
    }
}
