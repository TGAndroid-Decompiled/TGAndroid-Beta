package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ktg extends c4 {
    public static final Parcelable.Creator<ktg> CREATOR = new ltg((byte) 6);
    public final byte[] a;

    public ktg(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
