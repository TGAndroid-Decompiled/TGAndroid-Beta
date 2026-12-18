package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lf4 extends c4 {
    public static final Parcelable.Creator<lf4> CREATOR = new pzd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public lf4(String str, int i, long j, boolean z) {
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
        if (obj instanceof lf4) {
            lf4 lf4Var = (lf4) obj;
            if (ghf.a(this.a, lf4Var.a) && b() == lf4Var.b() && this.d == lf4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        lu4 lu4Var = new lu4(this);
        lu4Var.f(this.a, "name");
        lu4Var.f(Long.valueOf(b()), "version");
        lu4Var.f(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return lu4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        hkf.q(parcel, 3, 8);
        parcel.writeLong(b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.s(parcel, r);
    }

    public lf4(String str, long j) {
        this(str, -1, j, false);
    }
}
