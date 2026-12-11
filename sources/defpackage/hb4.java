package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hb4 extends c4 {
    public static final Parcelable.Creator<hb4> CREATOR = new bnd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public hb4(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        if (j == -1) {
            return this.b;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hb4) {
            hb4 hb4Var = (hb4) obj;
            if (d4f.a(this.a, hb4Var.a) && b() == hb4Var.b() && this.d == hb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        it4 it4Var = new it4(this);
        it4Var.d(this.a, "name");
        it4Var.d(Long.valueOf(b()), "version");
        it4Var.d(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return it4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        i7f.q(parcel, 3, 8);
        parcel.writeLong(b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        i7f.s(parcel, r);
    }

    public hb4(String str, long j) {
        this(str, -1, j, false);
    }
}
