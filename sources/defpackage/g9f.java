package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g9f extends c4 {
    public static final Parcelable.Creator<g9f> CREATOR = new i9f((byte) 4);
    public final byte[] a;

    public g9f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
