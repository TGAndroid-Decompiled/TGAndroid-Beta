package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fi0 extends c4 {
    public static final Parcelable.Creator<fi0> CREATOR = new kcd((byte) 17);
    public final ei0 a;
    public final bi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final di0 f;
    public final ci0 h;
    public final boolean n;

    public fi0(ei0 ei0Var, bi0 bi0Var, String str, boolean z, int i, di0 di0Var, ci0 ci0Var, boolean z2) {
        v2f.h(ei0Var);
        this.a = ei0Var;
        v2f.h(bi0Var);
        this.b = bi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = di0Var == null ? new di0(false, null, null) : di0Var;
        this.h = ci0Var == null ? new ci0(null, false) : ci0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fi0)) {
            return false;
        }
        fi0 fi0Var = (fi0) obj;
        if (!q1f.a(this.a, fi0Var.a) || !q1f.a(this.b, fi0Var.b) || !q1f.a(this.f, fi0Var.f) || !q1f.a(this.h, fi0Var.h) || !q1f.a(this.c, fi0Var.c) || this.d != fi0Var.d || this.e != fi0Var.e || this.n != fi0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.k(parcel, 2, this.b, i);
        w4f.l(parcel, 3, this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        w4f.k(parcel, 6, this.f, i);
        w4f.k(parcel, 7, this.h, i);
        w4f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        w4f.s(parcel, r);
    }
}
