package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nsf extends c4 {
    public static final Parcelable.Creator<nsf> CREATOR = new psf((byte) 4);
    public final byte[] a;

    public nsf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
