package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u7f extends c4 {
    public static final Parcelable.Creator<u7f> CREATOR = new lxe((byte) 20);
    public final byte[] a;

    public u7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
