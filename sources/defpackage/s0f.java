package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s0f extends c4 {
    public static final Parcelable.Creator<s0f> CREATOR = new t0f((byte) 6);
    public final byte[] a;

    public s0f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a);
        ucf.s(parcel, r);
    }
}
