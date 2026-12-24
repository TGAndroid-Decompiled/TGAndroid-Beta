package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class s07 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ql6 e = new ql6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<s07> CREATOR = new nzd((byte) 1);

    public s07(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s07)) {
            return false;
        }
        s07 s07Var = (s07) obj;
        if (this.a == s07Var.a && this.b == s07Var.b && this.c == s07Var.c && this.d == s07Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        ucf.s(parcel, r);
    }
}
