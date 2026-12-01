package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ha4 extends c4 {
    public static final Parcelable.Creator<ha4> CREATOR = new ujd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ha4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ha4) {
            ha4 ha4Var = (ha4) obj;
            if (r0f.a(this.a, ha4Var.a) && b() == ha4Var.b() && this.d == ha4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        ap4Var.a(this.a, "name");
        ap4Var.a(Long.valueOf(b()), "version");
        ap4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return ap4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        x3f.q(parcel, 3, 8);
        parcel.writeLong(b);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        x3f.s(parcel, r);
    }

    public ha4(String str, long j) {
        this(str, -1, j, false);
    }
}
