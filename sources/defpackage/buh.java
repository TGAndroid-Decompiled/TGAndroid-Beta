package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class buh extends c4 {
    public static final Parcelable.Creator<buh> CREATOR = new sjh((byte) 20);
    public final byte[] a;

    public buh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
