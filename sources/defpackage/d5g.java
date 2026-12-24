package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d5g extends c4 {
    public static final Parcelable.Creator<d5g> CREATOR = new psf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final jsf[] h;
    public final String n;
    public final u7g r;

    public d5g(String str, String str2, boolean z, int i, boolean z2, String str3, jsf[] jsfVarArr, String str4, u7g u7gVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = jsfVarArr;
        this.n = str4;
        this.r = u7gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5g)) {
            return false;
        }
        d5g d5gVar = (d5g) obj;
        if (this.c == d5gVar.c && this.d == d5gVar.d && this.e == d5gVar.e && tjf.a(this.a, d5gVar.a) && tjf.a(this.b, d5gVar.b) && tjf.a(this.f, d5gVar.f) && tjf.a(this.n, d5gVar.n) && tjf.a(this.r, d5gVar.r) && Arrays.equals(this.h, d5gVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.l(parcel, 6, this.f);
        umf.o(parcel, 7, this.h, i);
        umf.l(parcel, 11, this.n);
        umf.k(parcel, 12, this.r, i);
        umf.s(parcel, r);
    }
}
