package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class dc8 extends c4 {
    public static final Parcelable.Creator<dc8> CREATOR = new ynd((byte) 9);
    public boolean a;
    public boolean b;
    public me1 c;
    public boolean d;
    public iva e;
    public ArrayList f;
    public ld8 h;
    public kfc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        boolean z = this.a;
        vcf.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        vcf.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        vcf.k(parcel, 5, this.e, i);
        vcf.h(parcel, 6, this.f);
        vcf.k(parcel, 7, this.h, i);
        vcf.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        vcf.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        vcf.l(parcel, 10, this.s);
        vcf.b(parcel, 11, this.w);
        vcf.s(parcel, r);
    }
}
