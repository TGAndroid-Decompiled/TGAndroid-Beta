package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lve extends c4 {
    public static final Parcelable.Creator<lve> CREATOR = new mve((byte) 6);
    public final byte[] a;

    public lve(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
