package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hzd extends c4 {
    public static final Parcelable.Creator<hzd> CREATOR = new nzd((byte) 0);
    public final int a;

    public hzd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.s(parcel, r);
    }
}
