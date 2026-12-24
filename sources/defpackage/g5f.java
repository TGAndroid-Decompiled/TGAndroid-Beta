package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g5f extends c4 {
    public static final Parcelable.Creator<g5f> CREATOR = new gre((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public g5f(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.c(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
