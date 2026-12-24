package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new uhe((byte) 24);
    public String E;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public String w;
    public String x;
    public String y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.l(parcel, 5, this.d);
        vcf.l(parcel, 6, this.e);
        vcf.l(parcel, 7, this.f);
        vcf.l(parcel, 8, this.h);
        vcf.l(parcel, 9, this.n);
        vcf.l(parcel, 10, this.r);
        vcf.l(parcel, 11, this.s);
        vcf.l(parcel, 12, this.w);
        vcf.l(parcel, 13, this.x);
        vcf.l(parcel, 14, this.y);
        vcf.l(parcel, 15, this.E);
        vcf.s(parcel, r);
    }
}
