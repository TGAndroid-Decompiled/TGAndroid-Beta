package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tc4 extends c4 {
    public static final Parcelable.Creator<tc4> CREATOR = new mfg((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public tc4(String str, int i, long j, boolean z) {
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
        if (obj instanceof tc4) {
            tc4 tc4Var = (tc4) obj;
            if (kxh.a(this.a, tc4Var.a) && b() == tc4Var.b() && this.d == tc4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        kf4 kf4Var = new kf4(this);
        kf4Var.r(this.a, "name");
        kf4Var.r(Long.valueOf(b()), "version");
        kf4Var.r(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return kf4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        n0i.q(parcel, 3, 8);
        parcel.writeLong(b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.s(parcel, r);
    }

    public tc4(String str, long j) {
        this(str, -1, j, false);
    }
}
