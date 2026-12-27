package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ig4 extends c4 {
    public static final Parcelable.Creator<ig4> CREATOR = new klf((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ig4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ig4) {
            ig4 ig4Var = (ig4) obj;
            if (a3h.a(this.a, ig4Var.a) && b() == ig4Var.b() && this.d == ig4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        us4 us4Var = new us4(this);
        us4Var.d(this.a, "name");
        us4Var.d(Long.valueOf(b()), "version");
        us4Var.d(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return us4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        g6h.q(parcel, 3, 8);
        parcel.writeLong(b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        g6h.s(parcel, r);
    }

    public ig4(String str, long j) {
        this(str, -1, j, false);
    }
}
