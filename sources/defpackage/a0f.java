package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a0f extends c4 {
    public static final Parcelable.Creator<a0f> CREATOR = new rpe((byte) 20);
    public final byte[] a;

    public a0f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
