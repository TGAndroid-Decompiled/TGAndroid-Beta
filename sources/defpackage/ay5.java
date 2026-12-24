package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ay5 extends c4 {
    public static final Parcelable.Creator<ay5> CREATOR = new fjf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        vcf.s(parcel, r);
    }
}
