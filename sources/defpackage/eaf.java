package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eaf extends c4 {
    public static final Parcelable.Creator<eaf> CREATOR = new faf((byte) 6);
    public final byte[] a;

    public eaf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
