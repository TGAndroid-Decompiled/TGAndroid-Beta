package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a8f extends c4 {
    public static final Parcelable.Creator<a8f> CREATOR = new c8f((byte) 4);
    public final byte[] a;

    public a8f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
