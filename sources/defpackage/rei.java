package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rei extends c4 {
    public static final Parcelable.Creator<rei> CREATOR = new d2i((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final x1i[] h;
    public final String n;
    public final ihi r;

    public rei(String str, String str2, boolean z, int i, boolean z2, String str3, x1i[] x1iVarArr, String str4, ihi ihiVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = x1iVarArr;
        this.n = str4;
        this.r = ihiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rei)) {
            return false;
        }
        rei reiVar = (rei) obj;
        if (this.c == reiVar.c && this.d == reiVar.d && this.e == reiVar.e && tth.a(this.a, reiVar.a) && tth.a(this.b, reiVar.b) && tth.a(this.f, reiVar.f) && tth.a(this.n, reiVar.n) && tth.a(this.r, reiVar.r) && Arrays.equals(this.h, reiVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.l(parcel, 6, this.f);
        wwh.o(parcel, 7, this.h, i);
        wwh.l(parcel, 11, this.n);
        wwh.k(parcel, 12, this.r, i);
        wwh.s(parcel, r);
    }
}
