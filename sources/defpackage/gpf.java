package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gpf extends c4 {
    public static final Parcelable.Creator<gpf> CREATOR = new fjf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public gpf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        vcf.l(parcel, 3, this.c);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        vcf.s(parcel, r);
    }
}
