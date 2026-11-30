package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h1f extends c4 {
    public static final Parcelable.Creator<h1f> CREATOR = new xqe((byte) 20);
    public final byte[] a;

    public h1f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a);
        u2f.s(parcel, r);
    }
}
