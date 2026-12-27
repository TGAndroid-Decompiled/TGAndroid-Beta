package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class joh extends c4 {
    public static final Parcelable.Creator<joh> CREATOR = new vbh((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final pbh[] h;
    public final String n;
    public final brh r;

    public joh(String str, String str2, boolean z, int i, boolean z2, String str3, pbh[] pbhVarArr, String str4, brh brhVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = pbhVarArr;
        this.n = str4;
        this.r = brhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof joh)) {
            return false;
        }
        joh johVar = (joh) obj;
        if (this.c == johVar.c && this.d == johVar.d && this.e == johVar.e && a3h.a(this.a, johVar.a) && a3h.a(this.b, johVar.b) && a3h.a(this.f, johVar.f) && a3h.a(this.n, johVar.n) && a3h.a(this.r, johVar.r) && Arrays.equals(this.h, johVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.l(parcel, 6, this.f);
        g6h.o(parcel, 7, this.h, i);
        g6h.l(parcel, 11, this.n);
        g6h.k(parcel, 12, this.r, i);
        g6h.s(parcel, r);
    }
}
