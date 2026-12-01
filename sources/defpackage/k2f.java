package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k2f extends c4 {
    public static final Parcelable.Creator<k2f> CREATOR = new ase((byte) 20);
    public final byte[] a;

    public k2f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
