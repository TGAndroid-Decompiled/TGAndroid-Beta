package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qkf extends c4 {
    public static final Parcelable.Creator<qkf> CREATOR = new c8f((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final w7f[] h;
    public final String n;
    public final hnf r;

    public qkf(String str, String str2, boolean z, int i, boolean z2, String str3, w7f[] w7fVarArr, String str4, hnf hnfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = w7fVarArr;
        this.n = str4;
        this.r = hnfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkf)) {
            return false;
        }
        qkf qkfVar = (qkf) obj;
        if (this.c == qkfVar.c && this.d == qkfVar.d && this.e == qkfVar.e && fye.a(this.a, qkfVar.a) && fye.a(this.b, qkfVar.b) && fye.a(this.f, qkfVar.f) && fye.a(this.n, qkfVar.n) && fye.a(this.r, qkfVar.r) && Arrays.equals(this.h, qkfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.l(parcel, 6, this.f);
        m1f.o(parcel, 7, this.h, i);
        m1f.l(parcel, 11, this.n);
        m1f.k(parcel, 12, this.r, i);
        m1f.s(parcel, r);
    }
}
