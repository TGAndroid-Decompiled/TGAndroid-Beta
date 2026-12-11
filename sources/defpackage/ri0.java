package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ri0 extends c4 {
    public static final Parcelable.Creator<ri0> CREATOR = new qed((byte) 17);
    public final qi0 a;
    public final ni0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final pi0 f;
    public final oi0 h;
    public final boolean n;

    public ri0(qi0 qi0Var, ni0 ni0Var, String str, boolean z, int i, pi0 pi0Var, oi0 oi0Var, boolean z2) {
        f5f.h(qi0Var);
        this.a = qi0Var;
        f5f.h(ni0Var);
        this.b = ni0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = pi0Var == null ? new pi0(false, null, null) : pi0Var;
        this.h = oi0Var == null ? new oi0(null, false) : oi0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ri0)) {
            return false;
        }
        ri0 ri0Var = (ri0) obj;
        if (!d4f.a(this.a, ri0Var.a) || !d4f.a(this.b, ri0Var.b) || !d4f.a(this.f, ri0Var.f) || !d4f.a(this.h, ri0Var.h) || !d4f.a(this.c, ri0Var.c) || this.d != ri0Var.d || this.e != ri0Var.e || this.n != ri0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.k(parcel, 2, this.b, i);
        i7f.l(parcel, 3, this.c);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        i7f.k(parcel, 6, this.f, i);
        i7f.k(parcel, 7, this.h, i);
        i7f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        i7f.s(parcel, r);
    }
}
