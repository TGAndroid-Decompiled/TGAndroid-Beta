package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mte extends c4 {
    public static final Parcelable.Creator<mte> CREATOR = new uhe((byte) 16);
    public final int a;
    public final String b;

    public mte(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.l(parcel, 3, this.b);
        vcf.s(parcel, r);
    }
}
