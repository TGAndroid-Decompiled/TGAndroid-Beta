package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jaf extends c4 {
    public static final Parcelable.Creator<jaf> CREATOR = new laf((byte) 4);
    public final byte[] a;

    public jaf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
