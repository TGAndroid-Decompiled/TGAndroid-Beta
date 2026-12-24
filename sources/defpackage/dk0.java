package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dk0 extends c4 {
    public static final Parcelable.Creator<dk0> CREATOR = new vtd((byte) 17);
    public final ck0 a;
    public final zj0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final bk0 f;
    public final ak0 h;
    public final boolean n;

    public dk0(ck0 ck0Var, zj0 zj0Var, String str, boolean z, int i, bk0 bk0Var, ak0 ak0Var, boolean z2) {
        zkf.h(ck0Var);
        this.a = ck0Var;
        zkf.h(zj0Var);
        this.b = zj0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = bk0Var == null ? new bk0(false, null, null) : bk0Var;
        this.h = ak0Var == null ? new ak0(null, false) : ak0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dk0)) {
            return false;
        }
        dk0 dk0Var = (dk0) obj;
        if (!tjf.a(this.a, dk0Var.a) || !tjf.a(this.b, dk0Var.b) || !tjf.a(this.f, dk0Var.f) || !tjf.a(this.h, dk0Var.h) || !tjf.a(this.c, dk0Var.c) || this.d != dk0Var.d || this.e != dk0Var.e || this.n != dk0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.k(parcel, 2, this.b, i);
        umf.l(parcel, 3, this.c);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        umf.k(parcel, 6, this.f, i);
        umf.k(parcel, 7, this.h, i);
        umf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        umf.s(parcel, r);
    }
}
