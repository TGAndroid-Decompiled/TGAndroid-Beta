package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u3h extends c4 {
    public static final Parcelable.Creator<u3h> CREATOR = new ltg((byte) 20);
    public final byte[] a;

    public u3h(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
