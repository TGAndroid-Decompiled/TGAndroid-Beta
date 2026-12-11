package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fqe extends c4 {
    public static final Parcelable.Creator<fqe> CREATOR = new fce((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public fqe(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.c(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
