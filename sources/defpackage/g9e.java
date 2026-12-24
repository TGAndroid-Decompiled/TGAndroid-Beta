package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g9e extends c4 {
    public static final Parcelable.Creator<g9e> CREATOR = new u8e((byte) 1);
    public final int a;
    public final int b;

    public g9e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        vcf.s(parcel, r);
    }
}
