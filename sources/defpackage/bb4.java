package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bb4 extends c4 {
    public static final Parcelable.Creator<bb4> CREATOR = new vkd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public bb4(String str, int i, long j, boolean z) {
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
        if (obj instanceof bb4) {
            bb4 bb4Var = (bb4) obj;
            if (q1f.a(this.a, bb4Var.a) && b() == bb4Var.b() && this.d == bb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        tp4 tp4Var = new tp4(this);
        tp4Var.a(this.a, "name");
        tp4Var.a(Long.valueOf(b()), "version");
        tp4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return tp4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        w4f.q(parcel, 3, 8);
        parcel.writeLong(b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.s(parcel, r);
    }

    public bb4(String str, long j) {
        this(str, -1, j, false);
    }
}
