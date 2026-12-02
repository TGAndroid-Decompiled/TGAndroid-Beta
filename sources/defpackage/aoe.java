package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aoe extends c4 {
    public static final Parcelable.Creator<aoe> CREATOR = new z9e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public aoe(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.c(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
