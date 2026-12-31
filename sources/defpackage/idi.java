package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class idi extends e4 {
    public static final Parcelable.Creator<idi> CREATOR = new kdi((byte) 4);
    public final byte[] a;

    public idi(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
