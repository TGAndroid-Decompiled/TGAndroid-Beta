package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j94 extends c4 {
    public static final Parcelable.Creator<j94> CREATOR = new zgd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public j94(String str, int i, long j, boolean z) {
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
        if (obj instanceof j94) {
            j94 j94Var = (j94) obj;
            if (txe.a(this.a, j94Var.a) && b() == j94Var.b() && this.d == j94Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        rn4 rn4Var = new rn4(this);
        rn4Var.a(this.a, "name");
        rn4Var.a(Long.valueOf(b()), "version");
        rn4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return rn4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        a1f.q(parcel, 3, 8);
        parcel.writeLong(b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.s(parcel, r);
    }

    public j94(String str, long j) {
        this(str, -1, j, false);
    }
}
