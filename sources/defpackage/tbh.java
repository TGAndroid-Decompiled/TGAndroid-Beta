package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tbh extends c4 {
    public static final Parcelable.Creator<tbh> CREATOR = new vbh((byte) 4);
    public final byte[] a;

    public tbh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
