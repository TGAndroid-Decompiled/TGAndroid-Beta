package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class odf extends c4 {
    public static final Parcelable.Creator<odf> CREATOR = new qdf((byte) 4);
    public final byte[] a;

    public odf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
