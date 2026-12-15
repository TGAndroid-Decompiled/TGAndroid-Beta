package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sff extends c4 {
    public static final Parcelable.Creator<sff> CREATOR = new uff((byte) 4);
    public final byte[] a;

    public sff(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
