package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bqh extends e4 {
    public static final Parcelable.Creator<bqh> CREATOR = new cch((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public bqh(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.c(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
