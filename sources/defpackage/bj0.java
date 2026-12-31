package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bj0 extends e4 {
    public static final Parcelable.Creator<bj0> CREATOR = new veg((byte) 17);
    public final aj0 a;
    public final xi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final zi0 f;
    public final yi0 h;
    public final boolean n;

    public bj0(aj0 aj0Var, xi0 xi0Var, String str, boolean z, int i, zi0 zi0Var, yi0 yi0Var, boolean z2) {
        z6i.h(aj0Var);
        this.a = aj0Var;
        z6i.h(xi0Var);
        this.b = xi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = zi0Var == null ? new zi0(false, null, null) : zi0Var;
        this.h = yi0Var == null ? new yi0(null, false) : yi0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bj0)) {
            return false;
        }
        bj0 bj0Var = (bj0) obj;
        if (!t5i.a(this.a, bj0Var.a) || !t5i.a(this.b, bj0Var.b) || !t5i.a(this.f, bj0Var.f) || !t5i.a(this.h, bj0Var.h) || !t5i.a(this.c, bj0Var.c) || this.d != bj0Var.d || this.e != bj0Var.e || this.n != bj0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.k(parcel, 2, this.b, i);
        o8i.l(parcel, 3, this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        o8i.k(parcel, 6, this.f, i);
        o8i.k(parcel, 7, this.h, i);
        o8i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        o8i.s(parcel, r);
    }
}
