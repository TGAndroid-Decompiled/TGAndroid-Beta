package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a66 extends c4 {
    public static final Parcelable.Creator<a66> CREATOR = new nzd((byte) 22);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.s(parcel, r);
    }
}
