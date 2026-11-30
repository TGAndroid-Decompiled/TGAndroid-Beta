package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class epe extends c4 {
    public static final Parcelable.Creator<epe> CREATOR = new fpe((byte) 6);
    public final byte[] a;

    public epe(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
