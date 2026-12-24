package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rkd extends c4 {
    public static final Parcelable.Creator<rkd> CREATOR = new fkd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public rkd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        vcf.s(parcel, r);
    }
}
