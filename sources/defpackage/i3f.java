package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i3f extends c4 {
    public static final Parcelable.Creator<i3f> CREATOR = new zse((byte) 20);
    public final byte[] a;

    public i3f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
