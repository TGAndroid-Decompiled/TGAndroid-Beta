package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nz6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final bl6 e = new bl6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<nz6> CREATOR = new zvd((byte) 1);

    public nz6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nz6)) {
            return false;
        }
        nz6 nz6Var = (nz6) obj;
        if (this.a == nz6Var.a && this.b == nz6Var.b && this.c == nz6Var.c && this.d == nz6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        m9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m9f.s(parcel, r);
    }
}
