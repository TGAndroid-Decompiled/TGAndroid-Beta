package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ll5 extends c4 {
    public static final Parcelable.Creator<ll5> CREATOR = new nzd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ll5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.c(parcel, 3, this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
