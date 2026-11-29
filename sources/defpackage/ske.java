package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ske extends c4 {
    public static final Parcelable.Creator<ske> CREATOR = new q6e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public ske(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.c(parcel, 3, this.c);
        m1f.s(parcel, r);
    }
}
