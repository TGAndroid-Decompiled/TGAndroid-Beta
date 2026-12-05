package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qx6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ui6 e = new ui6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<qx6> CREATOR = new htd((byte) 1);

    public qx6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx6)) {
            return false;
        }
        qx6 qx6Var = (qx6) obj;
        if (this.a == qx6Var.a && this.b == qx6Var.b && this.c == qx6Var.c && this.d == qx6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        q6f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.s(parcel, r);
    }
}
