package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ise extends c4 {
    public static final Parcelable.Creator<ise> CREATOR = new hee((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public ise(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.c(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
