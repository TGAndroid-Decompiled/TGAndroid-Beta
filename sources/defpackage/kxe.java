package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kxe extends c4 {
    public static final Parcelable.Creator<kxe> CREATOR = new lxe((byte) 6);
    public final byte[] a;

    public kxe(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
