package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ab4 extends c4 {
    public static final Parcelable.Creator<ab4> CREATOR = new kmd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ab4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ab4) {
            ab4 ab4Var = (ab4) obj;
            if (k3f.a(this.a, ab4Var.a) && b() == ab4Var.b() && this.d == ab4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        cq4 cq4Var = new cq4(this);
        cq4Var.a(this.a, "name");
        cq4Var.a(Long.valueOf(b()), "version");
        cq4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return cq4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        q6f.q(parcel, 3, 8);
        parcel.writeLong(b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.s(parcel, r);
    }

    public ab4(String str, long j) {
        this(str, -1, j, false);
    }
}
