package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class el2 extends c4 {
    public static final Parcelable.Creator<el2> CREATOR = new m41((byte) 8);
    public final boolean a;

    public el2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.s(parcel, r);
    }
}
