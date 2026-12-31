package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sa4 extends e4 {
    public static final Parcelable.Creator<sa4> CREATOR = new bng((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public sa4(String str, int i, long j, boolean z) {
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
        if (obj instanceof sa4) {
            sa4 sa4Var = (sa4) obj;
            if (t5i.a(this.a, sa4Var.a) && b() == sa4Var.b() && this.d == sa4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        nw3 nw3Var = new nw3(this);
        nw3Var.j(this.a, "name");
        nw3Var.j(Long.valueOf(b()), "version");
        nw3Var.j(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return nw3Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        o8i.q(parcel, 3, 8);
        parcel.writeLong(b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.s(parcel, r);
    }

    public sa4(String str, long j) {
        this(str, -1, j, false);
    }
}
