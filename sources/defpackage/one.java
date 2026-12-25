package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class one extends c4 {
    public static final Parcelable.Creator<one> CREATOR = new yge((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public one(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i | 1);
        nlf.s(parcel, r);
    }
}
