package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nih extends c4 {
    public static final Parcelable.Creator<nih> CREATOR = new o4h((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public nih(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.c(parcel, 3, this.c);
        n0i.s(parcel, r);
    }
}
