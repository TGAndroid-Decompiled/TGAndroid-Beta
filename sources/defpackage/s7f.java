package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s7f extends c4 {
    public static final Parcelable.Creator<s7f> CREATOR = new jxe((byte) 20);
    public final byte[] a;

    public s7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
