package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mse extends c4 {
    public static final Parcelable.Creator<mse> CREATOR = new lee((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public mse(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.c(parcel, 3, this.c);
        q9f.s(parcel, r);
    }
}
