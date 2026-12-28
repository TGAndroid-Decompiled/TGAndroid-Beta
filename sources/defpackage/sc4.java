package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sc4 extends c4 {
    public static final Parcelable.Creator<sc4> CREATOR = new sbg((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public sc4(String str, int i, long j, boolean z) {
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
        if (obj instanceof sc4) {
            sc4 sc4Var = (sc4) obj;
            if (tth.a(this.a, sc4Var.a) && b() == sc4Var.b() && this.d == sc4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        jf4 jf4Var = new jf4(this);
        jf4Var.r(this.a, "name");
        jf4Var.r(Long.valueOf(b()), "version");
        jf4Var.r(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return jf4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        wwh.q(parcel, 3, 8);
        parcel.writeLong(b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.s(parcel, r);
    }

    public sc4(String str, long j) {
        this(str, -1, j, false);
    }
}
