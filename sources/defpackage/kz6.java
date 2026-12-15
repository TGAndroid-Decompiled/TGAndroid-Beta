package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kz6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final zk6 e = new zk6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<kz6> CREATOR = new pvd((byte) 1);

    public kz6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz6)) {
            return false;
        }
        kz6 kz6Var = (kz6) obj;
        if (this.a == kz6Var.a && this.b == kz6Var.b && this.c == kz6Var.c && this.d == kz6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.s(parcel, r);
    }
}
