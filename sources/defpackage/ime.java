package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class ime extends c4 {
    public static final Parcelable.Creator<ime> CREATOR = new rfe((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public ime(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 3, this.b, i | 1);
        hkf.s(parcel, r);
    }
}
