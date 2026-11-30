package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mu6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final mf6 e = new mf6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<mu6> CREATOR = new wnd((byte) 1);

    public mu6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu6)) {
            return false;
        }
        mu6 mu6Var = (mu6) obj;
        if (this.a == mu6Var.a && this.b == mu6Var.b && this.c == mu6Var.c && this.d == mu6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        a1f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.s(parcel, r);
    }
}
