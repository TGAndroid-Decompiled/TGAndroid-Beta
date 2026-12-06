package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ddf extends c4 {
    public static final Parcelable.Creator<ddf> CREATOR = new fdf((byte) 4);
    public final byte[] a;

    public ddf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
