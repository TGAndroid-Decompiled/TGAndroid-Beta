package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eg0 extends c4 {
    public static final Parcelable.Creator<eg0> CREATOR = new t0f((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = this.a;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        vcf.l(parcel, 3, this.b);
        vcf.s(parcel, r);
    }
}
