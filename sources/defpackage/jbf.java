package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jbf extends c4 {
    public static final Parcelable.Creator<jbf> CREATOR = new lbf((byte) 4);
    public final byte[] a;

    public jbf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
