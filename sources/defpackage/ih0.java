package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new p8d((byte) 17);
    public final hh0 a;
    public final eh0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final gh0 f;
    public final fh0 h;
    public final boolean n;

    public ih0(hh0 hh0Var, eh0 eh0Var, String str, boolean z, int i, gh0 gh0Var, fh0 fh0Var, boolean z2) {
        vye.h(hh0Var);
        this.a = hh0Var;
        vye.h(eh0Var);
        this.b = eh0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = gh0Var == null ? new gh0(false, null, null) : gh0Var;
        this.h = fh0Var == null ? new fh0(null, false) : fh0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ih0)) {
            return false;
        }
        ih0 ih0Var = (ih0) obj;
        if (!txe.a(this.a, ih0Var.a) || !txe.a(this.b, ih0Var.b) || !txe.a(this.f, ih0Var.f) || !txe.a(this.h, ih0Var.h) || !txe.a(this.c, ih0Var.c) || this.d != ih0Var.d || this.e != ih0Var.e || this.n != ih0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.k(parcel, 2, this.b, i);
        a1f.l(parcel, 3, this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        a1f.k(parcel, 6, this.f, i);
        a1f.k(parcel, 7, this.h, i);
        a1f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        a1f.s(parcel, r);
    }
}
