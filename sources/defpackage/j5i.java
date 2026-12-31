package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j5i extends e4 {
    public static final Parcelable.Creator<j5i> CREATOR = new avh((byte) 20);
    public final byte[] a;

    public j5i(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
