package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t2f extends c4 {
    public static final Parcelable.Creator<t2f> CREATOR = new roe((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public t2f(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.c(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
