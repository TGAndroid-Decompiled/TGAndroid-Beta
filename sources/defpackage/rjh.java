package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rjh extends c4 {
    public static final Parcelable.Creator<rjh> CREATOR = new sjh((byte) 6);
    public final byte[] a;

    public rjh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
