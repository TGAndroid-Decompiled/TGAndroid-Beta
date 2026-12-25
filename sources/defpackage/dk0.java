package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dk0 extends c4 {
    public static final Parcelable.Creator<dk0> CREATOR = new msd((byte) 17);
    public final ck0 a;
    public final zj0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final bk0 f;
    public final ak0 h;
    public final boolean n;

    public dk0(ck0 ck0Var, zj0 zj0Var, String str, boolean z, int i, bk0 bk0Var, ak0 ak0Var, boolean z2) {
        rjf.h(ck0Var);
        this.a = ck0Var;
        rjf.h(zj0Var);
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
        if (!lif.a(this.a, dk0Var.a) || !lif.a(this.b, dk0Var.b) || !lif.a(this.f, dk0Var.f) || !lif.a(this.h, dk0Var.h) || !lif.a(this.c, dk0Var.c) || this.d != dk0Var.d || this.e != dk0Var.e || this.n != dk0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.k(parcel, 2, this.b, i);
        nlf.l(parcel, 3, this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        nlf.k(parcel, 6, this.f, i);
        nlf.k(parcel, 7, this.h, i);
        nlf.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        nlf.s(parcel, r);
    }
}
