package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kse extends c4 {
    public static final Parcelable.Creator<kse> CREATOR = new jee((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public kse(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.c(parcel, 3, this.c);
        o9f.s(parcel, r);
    }
}
