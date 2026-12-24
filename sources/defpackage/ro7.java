package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ro7 extends c4 {
    public static final Parcelable.Creator<ro7> CREATOR = new fkd((byte) 5);
    public final int a;
    public final boolean b;

    public ro7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        vcf.s(parcel, r);
    }
}
