package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nqe extends c4 {
    public static final Parcelable.Creator<nqe> CREATOR = new mce((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public nqe(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.c(parcel, 3, this.c);
        r7f.s(parcel, r);
    }
}
