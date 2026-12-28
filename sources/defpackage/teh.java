package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class teh extends c4 {
    public static final Parcelable.Creator<teh> CREATOR = new u0h((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public teh(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.c(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
