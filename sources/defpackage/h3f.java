package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h3f extends c4 {
    public static final Parcelable.Creator<h3f> CREATOR = new yse((byte) 20);
    public final byte[] a;

    public h3f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
