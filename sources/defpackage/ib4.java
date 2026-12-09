package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ib4 extends c4 {
    public static final Parcelable.Creator<ib4> CREATOR = new ind((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ib4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ib4) {
            ib4 ib4Var = (ib4) obj;
            if (m4f.a(this.a, ib4Var.a) && b() == ib4Var.b() && this.d == ib4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        kt4 kt4Var = new kt4(this);
        kt4Var.d(this.a, "name");
        kt4Var.d(Long.valueOf(b()), "version");
        kt4Var.d(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return kt4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        r7f.q(parcel, 3, 8);
        parcel.writeLong(b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.s(parcel, r);
    }

    public ib4(String str, long j) {
        this(str, -1, j, false);
    }
}
