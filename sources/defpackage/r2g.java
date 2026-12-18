package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r2g extends c4 {
    public static final Parcelable.Creator<r2g> CREATOR = new cqf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final wpf[] h;
    public final String n;
    public final i5g r;

    public r2g(String str, String str2, boolean z, int i, boolean z2, String str3, wpf[] wpfVarArr, String str4, i5g i5gVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = wpfVarArr;
        this.n = str4;
        this.r = i5gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2g)) {
            return false;
        }
        r2g r2gVar = (r2g) obj;
        if (this.c == r2gVar.c && this.d == r2gVar.d && this.e == r2gVar.e && ghf.a(this.a, r2gVar.a) && ghf.a(this.b, r2gVar.b) && ghf.a(this.f, r2gVar.f) && ghf.a(this.n, r2gVar.n) && ghf.a(this.r, r2gVar.r) && Arrays.equals(this.h, r2gVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.l(parcel, 6, this.f);
        hkf.o(parcel, 7, this.h, i);
        hkf.l(parcel, 11, this.n);
        hkf.k(parcel, 12, this.r, i);
        hkf.s(parcel, r);
    }
}
