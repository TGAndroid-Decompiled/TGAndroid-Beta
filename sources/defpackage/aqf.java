package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class aqf extends c4 {
    public static final Parcelable.Creator<aqf> CREATOR = new cqf((byte) 4);
    public final byte[] a;

    public aqf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
