package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cbf extends c4 {
    public static final Parcelable.Creator<cbf> CREATOR = new t0f((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = this.a;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        vcf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.s(parcel, r);
    }
}
