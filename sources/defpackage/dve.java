package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dve extends c4 {
    public static final Parcelable.Creator<dve> CREATOR = new eve((byte) 6);
    public final byte[] a;

    public dve(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
