package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iaf extends c4 {
    public static final Parcelable.Creator<iaf> CREATOR = new kaf((byte) 4);
    public final byte[] a;

    public iaf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
