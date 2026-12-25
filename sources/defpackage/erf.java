package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class erf extends c4 {
    public static final Parcelable.Creator<erf> CREATOR = new grf((byte) 4);
    public final byte[] a;

    public erf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
