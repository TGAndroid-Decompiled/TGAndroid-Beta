package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oze extends c4 {
    public static final Parcelable.Creator<oze> CREATOR = new fpe((byte) 20);
    public final byte[] a;

    public oze(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
