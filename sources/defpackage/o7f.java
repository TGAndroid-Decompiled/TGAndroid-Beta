package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o7f extends c4 {
    public static final Parcelable.Creator<o7f> CREATOR = new q7f((byte) 4);
    public final byte[] a;

    public o7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
