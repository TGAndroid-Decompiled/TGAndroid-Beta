package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ii0 extends c4 {
    public static final Parcelable.Creator<ii0> CREATOR = new b9d((byte) 17);
    public final hi0 a;
    public final ei0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final gi0 f;
    public final fi0 h;
    public final boolean n;

    public ii0(hi0 hi0Var, ei0 ei0Var, String str, boolean z, int i, gi0 gi0Var, fi0 fi0Var, boolean z2) {
        hze.h(hi0Var);
        this.a = hi0Var;
        hze.h(ei0Var);
        this.b = ei0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = gi0Var == null ? new gi0(false, null, null) : gi0Var;
        this.h = fi0Var == null ? new fi0(null, false) : fi0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ii0)) {
            return false;
        }
        ii0 ii0Var = (ii0) obj;
        if (!fye.a(this.a, ii0Var.a) || !fye.a(this.b, ii0Var.b) || !fye.a(this.f, ii0Var.f) || !fye.a(this.h, ii0Var.h) || !fye.a(this.c, ii0Var.c) || this.d != ii0Var.d || this.e != ii0Var.e || this.n != ii0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.k(parcel, 2, this.b, i);
        m1f.l(parcel, 3, this.c);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        m1f.k(parcel, 6, this.f, i);
        m1f.k(parcel, 7, this.h, i);
        m1f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        m1f.s(parcel, r);
    }
}
