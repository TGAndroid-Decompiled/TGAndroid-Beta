package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hj0 extends c4 {
    public static final Parcelable.Creator<hj0> CREATOR = new f7g((byte) 17);
    public final gj0 a;
    public final dj0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final fj0 f;
    public final ej0 h;
    public final boolean n;

    public hj0(gj0 gj0Var, dj0 dj0Var, String str, boolean z, int i, fj0 fj0Var, ej0 ej0Var, boolean z2) {
        ryh.h(gj0Var);
        this.a = gj0Var;
        ryh.h(dj0Var);
        this.b = dj0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = fj0Var == null ? new fj0(false, null, null) : fj0Var;
        this.h = ej0Var == null ? new ej0(null, false) : ej0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hj0)) {
            return false;
        }
        hj0 hj0Var = (hj0) obj;
        if (!kxh.a(this.a, hj0Var.a) || !kxh.a(this.b, hj0Var.b) || !kxh.a(this.f, hj0Var.f) || !kxh.a(this.h, hj0Var.h) || !kxh.a(this.c, hj0Var.c) || this.d != hj0Var.d || this.e != hj0Var.e || this.n != hj0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.k(parcel, 2, this.b, i);
        n0i.l(parcel, 3, this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        n0i.k(parcel, 6, this.f, i);
        n0i.k(parcel, 7, this.h, i);
        n0i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        n0i.s(parcel, r);
    }
}
