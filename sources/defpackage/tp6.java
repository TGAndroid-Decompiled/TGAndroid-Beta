package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tp6 extends c4 {
    public static final Parcelable.Creator<tp6> CREATOR = new fjf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public rp6 M;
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
    public int w;
    public ArrayList x;
    public n4c y;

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
        int i2 = this.w;
        vcf.q(parcel, 12, 4);
        parcel.writeInt(i2);
        vcf.p(parcel, 13, this.x);
        vcf.k(parcel, 14, this.y, i);
        vcf.p(parcel, 15, this.E);
        vcf.l(parcel, 16, this.F);
        vcf.l(parcel, 17, this.G);
        vcf.p(parcel, 18, this.H);
        boolean z = this.I;
        vcf.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.p(parcel, 20, this.J);
        vcf.p(parcel, 21, this.K);
        vcf.p(parcel, 22, this.L);
        vcf.k(parcel, 23, this.M, i);
        vcf.s(parcel, r);
    }
}
