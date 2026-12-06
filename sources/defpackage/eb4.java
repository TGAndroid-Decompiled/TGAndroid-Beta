package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eb4 extends c4 {
    public static final Parcelable.Creator<eb4> CREATOR = new pmd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public eb4(String str, int i, long j, boolean z) {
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
        if (obj instanceof eb4) {
            eb4 eb4Var = (eb4) obj;
            if (o3f.a(this.a, eb4Var.a) && b() == eb4Var.b() && this.d == eb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        et4 et4Var = new et4(this);
        et4Var.d(this.a, "name");
        et4Var.d(Long.valueOf(b()), "version");
        et4Var.d(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return et4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        u6f.q(parcel, 3, 8);
        parcel.writeLong(b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.s(parcel, r);
    }

    public eb4(String str, long j) {
        this(str, -1, j, false);
    }
}
