package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u5i extends c4 {
    public static final Parcelable.Creator<u5i> CREATOR = new w5i((byte) 4);
    public final byte[] a;

    public u5i(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
