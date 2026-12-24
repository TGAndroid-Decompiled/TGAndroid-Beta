package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hg0 extends c4 {
    public static final Parcelable.Creator<hg0> CREATOR = new t0f((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        int i2 = this.c;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        vcf.s(parcel, r);
    }
}
