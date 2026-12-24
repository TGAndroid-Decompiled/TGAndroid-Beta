package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hyf extends c4 {
    public static final Parcelable.Creator<hyf> CREATOR = new fjf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public hyf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        vcf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        vcf.s(parcel, r);
    }
}
