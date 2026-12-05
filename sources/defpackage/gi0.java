package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gi0 extends c4 {
    public static final Parcelable.Creator<gi0> CREATOR = new ydd((byte) 17);
    public final fi0 a;
    public final ci0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final ei0 f;
    public final di0 h;
    public final boolean n;

    public gi0(fi0 fi0Var, ci0 ci0Var, String str, boolean z, int i, ei0 ei0Var, di0 di0Var, boolean z2) {
        n4f.h(fi0Var);
        this.a = fi0Var;
        n4f.h(ci0Var);
        this.b = ci0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = ei0Var == null ? new ei0(false, null, null) : ei0Var;
        this.h = di0Var == null ? new di0(null, false) : di0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gi0)) {
            return false;
        }
        gi0 gi0Var = (gi0) obj;
        if (!k3f.a(this.a, gi0Var.a) || !k3f.a(this.b, gi0Var.b) || !k3f.a(this.f, gi0Var.f) || !k3f.a(this.h, gi0Var.h) || !k3f.a(this.c, gi0Var.c) || this.d != gi0Var.d || this.e != gi0Var.e || this.n != gi0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.k(parcel, 2, this.b, i);
        q6f.l(parcel, 3, this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q6f.k(parcel, 6, this.f, i);
        q6f.k(parcel, 7, this.h, i);
        q6f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        q6f.s(parcel, r);
    }
}
