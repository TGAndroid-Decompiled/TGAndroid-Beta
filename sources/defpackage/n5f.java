package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n5f extends c4 {
    public static final Parcelable.Creator<n5f> CREATOR = new eve((byte) 20);
    public final byte[] a;

    public n5f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
