package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class q7f extends c4 {
    public static final Parcelable.Creator<q7f> CREATOR = new hxe((byte) 20);
    public final byte[] a;

    public q7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
