package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lpf extends c4 {
    public static final Parcelable.Creator<lpf> CREATOR = new fjf((byte) 11);
    public final float a;
    public final int b;

    public lpf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.s(parcel, r);
    }
}
