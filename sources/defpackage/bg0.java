package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new uhe((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = this.a;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.l(parcel, 5, this.d);
        vcf.s(parcel, r);
    }
}
