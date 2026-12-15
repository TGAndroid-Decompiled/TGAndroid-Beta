package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gff extends c4 {
    public static final Parcelable.Creator<gff> CREATOR = new iff((byte) 4);
    public final byte[] a;

    public gff(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
