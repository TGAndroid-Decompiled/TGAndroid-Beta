package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dwa extends c4 {
    public static final Parcelable.Creator<dwa> CREATOR = new fkd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final v89 r;

    public dwa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, v89 v89Var) {
        saf.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = v89Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dwa)) {
            return false;
        }
        dwa dwaVar = (dwa) obj;
        if (!p9f.a(this.a, dwaVar.a) || !p9f.a(this.b, dwaVar.b) || !p9f.a(this.c, dwaVar.c) || !p9f.a(this.d, dwaVar.d) || !p9f.a(this.e, dwaVar.e) || !p9f.a(this.f, dwaVar.f) || !p9f.a(this.h, dwaVar.h) || !p9f.a(this.n, dwaVar.n) || !p9f.a(this.r, dwaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.l(parcel, 3, this.c);
        vcf.l(parcel, 4, this.d);
        vcf.k(parcel, 5, this.e, i);
        vcf.l(parcel, 6, this.f);
        vcf.l(parcel, 7, this.h);
        vcf.l(parcel, 8, this.n);
        vcf.k(parcel, 9, this.r, i);
        vcf.s(parcel, r);
    }
}
