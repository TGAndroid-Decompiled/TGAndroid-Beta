package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qi0 extends c4 {
    public static final Parcelable.Creator<qi0> CREATOR = new xed((byte) 17);
    public final pi0 a;
    public final mi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final oi0 f;
    public final ni0 h;
    public final boolean n;

    public qi0(pi0 pi0Var, mi0 mi0Var, String str, boolean z, int i, oi0 oi0Var, ni0 ni0Var, boolean z2) {
        o5f.h(pi0Var);
        this.a = pi0Var;
        o5f.h(mi0Var);
        this.b = mi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = oi0Var == null ? new oi0(false, null, null) : oi0Var;
        this.h = ni0Var == null ? new ni0(null, false) : ni0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qi0)) {
            return false;
        }
        qi0 qi0Var = (qi0) obj;
        if (!m4f.a(this.a, qi0Var.a) || !m4f.a(this.b, qi0Var.b) || !m4f.a(this.f, qi0Var.f) || !m4f.a(this.h, qi0Var.h) || !m4f.a(this.c, qi0Var.c) || this.d != qi0Var.d || this.e != qi0Var.e || this.n != qi0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.k(parcel, 2, this.b, i);
        r7f.l(parcel, 3, this.c);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        r7f.k(parcel, 6, this.f, i);
        r7f.k(parcel, 7, this.h, i);
        r7f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        r7f.s(parcel, r);
    }
}
