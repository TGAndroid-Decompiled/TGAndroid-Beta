package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mog extends c4 {
    public static final Parcelable.Creator<mog> CREATOR = new mag((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public mog(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.c(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
