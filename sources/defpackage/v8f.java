package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v8f extends c4 {
    public static final Parcelable.Creator<v8f> CREATOR = new w8f((byte) 6);
    public final byte[] a;

    public v8f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
