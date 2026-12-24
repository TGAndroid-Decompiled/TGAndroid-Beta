package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aod extends c4 {
    public static final Parcelable.Creator<aod> CREATOR = new psd((byte) 15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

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
        boolean z = this.s;
        vcf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.l(parcel, 12, this.w);
        vcf.s(parcel, r);
    }
}
