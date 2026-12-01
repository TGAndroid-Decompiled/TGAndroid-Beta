package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ane extends c4 {
    public static final Parcelable.Creator<ane> CREATOR = new z8e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public ane(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.c(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
