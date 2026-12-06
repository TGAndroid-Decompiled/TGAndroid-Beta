package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class upe extends c4 {
    public static final Parcelable.Creator<upe> CREATOR = new tbe((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public upe(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.c(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
