package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dj0 extends c4 {
    public static final Parcelable.Creator<dj0> CREATOR = new ird((byte) 17);
    public final cj0 a;
    public final zi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final bj0 f;
    public final aj0 h;
    public final boolean n;

    public dj0(cj0 cj0Var, zi0 zi0Var, String str, boolean z, int i, bj0 bj0Var, aj0 aj0Var, boolean z2) {
        mif.h(cj0Var);
        this.a = cj0Var;
        mif.h(zi0Var);
        this.b = zi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = bj0Var == null ? new bj0(false, null, null) : bj0Var;
        this.h = aj0Var == null ? new aj0(null, false) : aj0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dj0)) {
            return false;
        }
        dj0 dj0Var = (dj0) obj;
        if (!ghf.a(this.a, dj0Var.a) || !ghf.a(this.b, dj0Var.b) || !ghf.a(this.f, dj0Var.f) || !ghf.a(this.h, dj0Var.h) || !ghf.a(this.c, dj0Var.c) || this.d != dj0Var.d || this.e != dj0Var.e || this.n != dj0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.k(parcel, 2, this.b, i);
        hkf.l(parcel, 3, this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        hkf.k(parcel, 6, this.f, i);
        hkf.k(parcel, 7, this.h, i);
        hkf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        hkf.s(parcel, r);
    }
}
