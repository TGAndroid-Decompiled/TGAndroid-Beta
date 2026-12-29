package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lii extends c4 {
    public static final Parcelable.Creator<lii> CREATOR = new w5i((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final q5i[] h;
    public final String n;
    public final cli r;

    public lii(String str, String str2, boolean z, int i, boolean z2, String str3, q5i[] q5iVarArr, String str4, cli cliVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = q5iVarArr;
        this.n = str4;
        this.r = cliVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lii)) {
            return false;
        }
        lii liiVar = (lii) obj;
        if (this.c == liiVar.c && this.d == liiVar.d && this.e == liiVar.e && kxh.a(this.a, liiVar.a) && kxh.a(this.b, liiVar.b) && kxh.a(this.f, liiVar.f) && kxh.a(this.n, liiVar.n) && kxh.a(this.r, liiVar.r) && Arrays.equals(this.h, liiVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        n0i.l(parcel, 6, this.f);
        n0i.o(parcel, 7, this.h, i);
        n0i.l(parcel, 11, this.n);
        n0i.k(parcel, 12, this.r, i);
        n0i.s(parcel, r);
    }
}
