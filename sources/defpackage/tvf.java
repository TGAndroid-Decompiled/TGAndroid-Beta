package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tvf extends c4 {
    public static final Parcelable.Creator<tvf> CREATOR = new fjf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final zif[] h;
    public final String n;
    public final kyf r;

    public tvf(String str, String str2, boolean z, int i, boolean z2, String str3, zif[] zifVarArr, String str4, kyf kyfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = zifVarArr;
        this.n = str4;
        this.r = kyfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tvf)) {
            return false;
        }
        tvf tvfVar = (tvf) obj;
        if (this.c == tvfVar.c && this.d == tvfVar.d && this.e == tvfVar.e && p9f.a(this.a, tvfVar.a) && p9f.a(this.b, tvfVar.b) && p9f.a(this.f, tvfVar.f) && p9f.a(this.n, tvfVar.n) && p9f.a(this.r, tvfVar.r) && Arrays.equals(this.h, tvfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        vcf.l(parcel, 6, this.f);
        vcf.o(parcel, 7, this.h, i);
        vcf.l(parcel, 11, this.n);
        vcf.k(parcel, 12, this.r, i);
        vcf.s(parcel, r);
    }
}
