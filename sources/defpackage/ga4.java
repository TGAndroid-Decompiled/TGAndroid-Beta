package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ga4 extends c4 {
    public static final Parcelable.Creator<ga4> CREATOR = new rjd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public ga4(String str, int i, long j, boolean z) {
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
        if (obj instanceof ga4) {
            ga4 ga4Var = (ga4) obj;
            if (o0f.a(this.a, ga4Var.a) && b() == ga4Var.b() && this.d == ga4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        zo4 zo4Var = new zo4(this);
        zo4Var.a(this.a, "name");
        zo4Var.a(Long.valueOf(b()), "version");
        zo4Var.a(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return zo4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        u3f.q(parcel, 3, 8);
        parcel.writeLong(b);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u3f.s(parcel, r);
    }

    public ga4(String str, long j) {
        this(str, -1, j, false);
    }
}
