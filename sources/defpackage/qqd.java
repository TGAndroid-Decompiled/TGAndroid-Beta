package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qqd extends c4 {
    public static final Parcelable.Creator<qqd> CREATOR = new ynd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public qqd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        vcf.s(parcel, r);
    }
}
