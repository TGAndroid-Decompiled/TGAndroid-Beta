package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class oz6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final cl6 e = new cl6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<oz6> CREATOR = new bwd((byte) 1);

    public oz6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz6)) {
            return false;
        }
        oz6 oz6Var = (oz6) obj;
        if (this.a == oz6Var.a && this.b == oz6Var.b && this.c == oz6Var.c && this.d == oz6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        o9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o9f.s(parcel, r);
    }
}
