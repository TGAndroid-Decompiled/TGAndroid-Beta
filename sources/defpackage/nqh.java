package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nqh extends e4 {
    public static final Parcelable.Creator<nqh> CREATOR = new cch((byte) 27);
    public final int a;
    public final int b;

    public nqh(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o8i.s(parcel, r);
    }
}
