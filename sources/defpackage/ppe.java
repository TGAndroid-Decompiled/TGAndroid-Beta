package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ppe extends c4 {
    public static final Parcelable.Creator<ppe> CREATOR = new obe((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public ppe(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.c(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
