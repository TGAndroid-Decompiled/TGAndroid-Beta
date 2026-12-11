package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class py6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final dk6 e = new dk6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<py6> CREATOR = new ytd((byte) 1);

    public py6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py6)) {
            return false;
        }
        py6 py6Var = (py6) obj;
        if (this.a == py6Var.a && this.b == py6Var.b && this.c == py6Var.c && this.d == py6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        i7f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        i7f.s(parcel, r);
    }
}
