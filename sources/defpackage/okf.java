package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class okf extends c4 {
    public static final Parcelable.Creator<okf> CREATOR = new faf((byte) 20);
    public final byte[] a;

    public okf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
