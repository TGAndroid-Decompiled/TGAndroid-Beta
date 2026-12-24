package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rp6 extends c4 {
    public static final Parcelable.Creator<rp6> CREATOR = new t0f((byte) 10);
    public String a;
    public sp6 b;
    public n4c c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.k(parcel, 5, this.c, i);
        vcf.s(parcel, r);
    }
}
