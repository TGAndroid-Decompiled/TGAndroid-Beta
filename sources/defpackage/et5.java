package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class et5 extends c4 {
    public static final Parcelable.Creator<et5> CREATOR = new uhe((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public et5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
