package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cjf extends c4 {
    public static final Parcelable.Creator<cjf> CREATOR = new ejf((byte) 4);
    public final byte[] a;

    public cjf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
