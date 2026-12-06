package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sue extends c4 {
    public static final Parcelable.Creator<sue> CREATOR = new tue((byte) 6);
    public final byte[] a;

    public sue(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
