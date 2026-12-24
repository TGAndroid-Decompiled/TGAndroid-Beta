package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k6e extends c4 {
    public static final Parcelable.Creator<k6e> CREATOR = new u8e((byte) 15);
    public final long a;
    public final ll5[] b;
    public final int c;
    public final boolean d;

    public k6e(long j, ll5[] ll5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ll5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        vcf.o(parcel, 3, this.b, i);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        vcf.s(parcel, r);
    }
}
