package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class k75 extends c4 {
    public static final Parcelable.Creator<k75> CREATOR = new w47((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public k75(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.b(parcel, 3, this.c);
        vcf.s(parcel, r);
    }
}
