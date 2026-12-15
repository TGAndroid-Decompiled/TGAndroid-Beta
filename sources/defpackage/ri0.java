package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ri0 extends c4 {
    public static final Parcelable.Creator<ri0> CREATOR = new vgd((byte) 17);
    public final qi0 a;
    public final ni0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final pi0 f;
    public final oi0 h;
    public final boolean n;

    public ri0(qi0 qi0Var, ni0 ni0Var, String str, boolean z, int i, pi0 pi0Var, oi0 oi0Var, boolean z2) {
        n7f.h(qi0Var);
        this.a = qi0Var;
        n7f.h(ni0Var);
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
        if (!l6f.a(this.a, ri0Var.a) || !l6f.a(this.b, ri0Var.b) || !l6f.a(this.f, ri0Var.f) || !l6f.a(this.h, ri0Var.h) || !l6f.a(this.c, ri0Var.c) || this.d != ri0Var.d || this.e != ri0Var.e || this.n != ri0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.k(parcel, 2, this.b, i);
        q9f.l(parcel, 3, this.c);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q9f.k(parcel, 6, this.f, i);
        q9f.k(parcel, 7, this.h, i);
        q9f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        q9f.s(parcel, r);
    }
}
