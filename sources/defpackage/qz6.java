package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qz6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final el6 e = new el6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<qz6> CREATOR = new oig((byte) 1);

    public qz6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz6)) {
            return false;
        }
        qz6 qz6Var = (qz6) obj;
        if (this.a == qz6Var.a && this.b == qz6Var.b && this.c == qz6Var.c && this.d == qz6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        wwh.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.s(parcel, r);
    }
}
