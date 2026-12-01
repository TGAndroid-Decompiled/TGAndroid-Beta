package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j2f extends c4 {
    public static final Parcelable.Creator<j2f> CREATOR = new zre((byte) 20);
    public final byte[] a;

    public j2f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
