package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lnh extends c4 {
    public static final Parcelable.Creator<lnh> CREATOR = new mnh((byte) 6);
    public final byte[] a;

    public lnh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
