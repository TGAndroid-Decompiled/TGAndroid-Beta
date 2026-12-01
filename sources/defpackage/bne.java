package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bne extends c4 {
    public static final Parcelable.Creator<bne> CREATOR = new a9e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public bne(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.c(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
