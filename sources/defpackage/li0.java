package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class li0 extends c4 {
    public static final Parcelable.Creator<li0> CREATOR = new eed((byte) 17);
    public final ki0 a;
    public final hi0 b;
    public final String c;
    public final boolean d;
    public final int e;
    public final ji0 f;
    public final ii0 h;
    public final boolean n;

    public li0(ki0 ki0Var, hi0 hi0Var, String str, boolean z, int i, ji0 ji0Var, ii0 ii0Var, boolean z2) {
        r4f.h(ki0Var);
        this.a = ki0Var;
        r4f.h(hi0Var);
        this.b = hi0Var;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = ji0Var == null ? new ji0(false, null, null) : ji0Var;
        this.h = ii0Var == null ? new ii0(null, false) : ii0Var;
        this.n = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof li0)) {
            return false;
        }
        li0 li0Var = (li0) obj;
        if (!o3f.a(this.a, li0Var.a) || !o3f.a(this.b, li0Var.b) || !o3f.a(this.f, li0Var.f) || !o3f.a(this.h, li0Var.h) || !o3f.a(this.c, li0Var.c) || this.d != li0Var.d || this.e != li0Var.e || this.n != li0Var.n) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.n)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.k(parcel, 2, this.b, i);
        u6f.l(parcel, 3, this.c);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u6f.k(parcel, 6, this.f, i);
        u6f.k(parcel, 7, this.h, i);
        u6f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        u6f.s(parcel, r);
    }
}
