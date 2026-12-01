package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mw6 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ph6 e = new ph6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<mw6> CREATOR = new rqd((byte) 1);

    public mw6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw6)) {
            return false;
        }
        mw6 mw6Var = (mw6) obj;
        if (this.a == mw6Var.a && this.b == mw6Var.b && this.c == mw6Var.c && this.d == mw6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        x3f.s(parcel, r);
    }
}
