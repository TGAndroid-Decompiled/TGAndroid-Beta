package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ov6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final rg6 e = new rg6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<ov6> CREATOR = new opd((byte) 1);

    public ov6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov6)) {
            return false;
        }
        ov6 ov6Var = (ov6) obj;
        if (this.a == ov6Var.a && this.b == ov6Var.b && this.c == ov6Var.c && this.d == ov6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        u2f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.s(parcel, r);
    }
}
