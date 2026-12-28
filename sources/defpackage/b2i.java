package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b2i extends c4 {
    public static final Parcelable.Creator<b2i> CREATOR = new d2i((byte) 4);
    public final byte[] a;

    public b2i(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
