package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i7d extends c4 {
    public static final Parcelable.Creator<i7d> CREATOR = new fjf((byte) 9);
    public String a;
    public String b;
    public n4c c;
    public snc d;
    public snc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.k(parcel, 4, this.c, i);
        vcf.k(parcel, 5, this.d, i);
        vcf.k(parcel, 6, this.e, i);
        vcf.s(parcel, r);
    }
}
