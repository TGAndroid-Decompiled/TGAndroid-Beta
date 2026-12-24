package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uve extends c4 {
    public static final Parcelable.Creator<uve> CREATOR = new uhe((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public uve(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.c(parcel, 3, this.c);
        vcf.s(parcel, r);
    }
}
