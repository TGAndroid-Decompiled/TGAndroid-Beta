package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class l94 extends c4 {
    public static final Parcelable.Creator<l94> CREATOR = new rid((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public l94(String str, int i, long j, boolean z) {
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
        if (obj instanceof l94) {
            l94 l94Var = (l94) obj;
            if (nze.a(this.a, l94Var.a) && b() == l94Var.b() && this.d == l94Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        wn4 wn4Var = new wn4(this);
        wn4Var.a(this.a, "name");
        wn4Var.a(Long.valueOf(b()), "version");
        wn4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return wn4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        u2f.q(parcel, 3, 8);
        parcel.writeLong(b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u2f.s(parcel, r);
    }

    public l94(String str, long j) {
        this(str, -1, j, false);
    }
}
