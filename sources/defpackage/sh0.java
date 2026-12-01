package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sh0 extends c4 {
    public static final Parcelable.Creator<sh0> CREATOR = new lbd((byte) 17);
    public final rh0 a;
    public final oh0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final qh0 f;
    public final ph0 h;
    public final boolean n;

    public sh0(rh0 rh0Var, oh0 oh0Var, String str, boolean z, int i, qh0 qh0Var, ph0 ph0Var, boolean z2) {
        x1f.h(rh0Var);
        this.a = rh0Var;
        x1f.h(oh0Var);
        this.b = oh0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = qh0Var == null ? new qh0(false, null, null) : qh0Var;
        this.h = ph0Var == null ? new ph0(null, false) : ph0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sh0)) {
            return false;
        }
        sh0 sh0Var = (sh0) obj;
        if (!s0f.a(this.a, sh0Var.a) || !s0f.a(this.b, sh0Var.b) || !s0f.a(this.f, sh0Var.f) || !s0f.a(this.h, sh0Var.h) || !s0f.a(this.c, sh0Var.c) || this.d != sh0Var.d || this.e != sh0Var.e || this.n != sh0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.k(parcel, 2, this.b, i);
        y3f.l(parcel, 3, this.c);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        y3f.k(parcel, 6, this.f, i);
        y3f.k(parcel, 7, this.h, i);
        y3f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        y3f.s(parcel, r);
    }
}
