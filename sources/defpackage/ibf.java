package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ibf extends c4 {
    public static final Parcelable.Creator<ibf> CREATOR = new kbf((byte) 4);
    public final byte[] a;

    public ibf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
