package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cbf extends c4 {
    public static final Parcelable.Creator<cbf> CREATOR = new t0f((byte) 20);
    public final byte[] a;

    public cbf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a);
        ucf.s(parcel, r);
    }
}
