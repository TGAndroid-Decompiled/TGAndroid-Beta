package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eqf extends c4 {
    public static final Parcelable.Creator<eqf> CREATOR = new qdf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final kdf[] h;
    public final String n;
    public final vsf r;

    public eqf(String str, String str2, boolean z, int i, boolean z2, String str3, kdf[] kdfVarArr, String str4, vsf vsfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = kdfVarArr;
        this.n = str4;
        this.r = vsfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqf)) {
            return false;
        }
        eqf eqfVar = (eqf) obj;
        if (this.c == eqfVar.c && this.d == eqfVar.d && this.e == eqfVar.e && d4f.a(this.a, eqfVar.a) && d4f.a(this.b, eqfVar.b) && d4f.a(this.f, eqfVar.f) && d4f.a(this.n, eqfVar.n) && d4f.a(this.r, eqfVar.r) && Arrays.equals(this.h, eqfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        i7f.l(parcel, 6, this.f);
        i7f.o(parcel, 7, this.h, i);
        i7f.l(parcel, 11, this.n);
        i7f.k(parcel, 12, this.r, i);
        i7f.s(parcel, r);
    }
}
