package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mqf extends c4 {
    public static final Parcelable.Creator<mqf> CREATOR = new ydf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final sdf[] h;
    public final String n;
    public final dtf r;

    public mqf(String str, String str2, boolean z, int i, boolean z2, String str3, sdf[] sdfVarArr, String str4, dtf dtfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = sdfVarArr;
        this.n = str4;
        this.r = dtfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqf)) {
            return false;
        }
        mqf mqfVar = (mqf) obj;
        if (this.c == mqfVar.c && this.d == mqfVar.d && this.e == mqfVar.e && m4f.a(this.a, mqfVar.a) && m4f.a(this.b, mqfVar.b) && m4f.a(this.f, mqfVar.f) && m4f.a(this.n, mqfVar.n) && m4f.a(this.r, mqfVar.r) && Arrays.equals(this.h, mqfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.l(parcel, 6, this.f);
        r7f.o(parcel, 7, this.h, i);
        r7f.l(parcel, 11, this.n);
        r7f.k(parcel, 12, this.r, i);
        r7f.s(parcel, r);
    }
}
