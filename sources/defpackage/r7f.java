package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r7f extends c4 {
    public static final Parcelable.Creator<r7f> CREATOR = new s7f((byte) 6);
    public final byte[] a;

    public r7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
