package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g67 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final pr6 e = new pr6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<g67> CREATOR = new q7e((byte) 1);

    public g67(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g67)) {
            return false;
        }
        g67 g67Var = (g67) obj;
        if (this.a == g67Var.a && this.b == g67Var.b && this.c == g67Var.c && this.d == g67Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        nlf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.s(parcel, r);
    }
}
