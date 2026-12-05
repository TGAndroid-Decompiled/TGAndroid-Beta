package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nue extends c4 {
    public static final Parcelable.Creator<nue> CREATOR = new oue((byte) 6);
    public final byte[] a;

    public nue(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
