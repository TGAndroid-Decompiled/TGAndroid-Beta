package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class o67 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final lr6 e = new lr6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<o67> CREATOR = new gsf((byte) 1);

    public o67(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o67)) {
            return false;
        }
        o67 o67Var = (o67) obj;
        if (this.a == o67Var.a && this.b == o67Var.b && this.c == o67Var.c && this.d == o67Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        g6h.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.s(parcel, r);
    }
}
