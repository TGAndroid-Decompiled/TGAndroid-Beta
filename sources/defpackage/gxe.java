package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gxe extends c4 {
    public static final Parcelable.Creator<gxe> CREATOR = new hxe((byte) 6);
    public final byte[] a;

    public gxe(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
