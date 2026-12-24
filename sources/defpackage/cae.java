package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cae extends c4 {
    public static final Parcelable.Creator<cae> CREATOR = new u8e((byte) 3);
    public final int a;
    public final urd b;

    public cae(int i, urd urdVar) {
        this.a = i;
        this.b = urdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.k(parcel, 3, this.b, i);
        vcf.s(parcel, r);
    }
}
