package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class t9h extends e4 {
    public static final Parcelable.Creator<t9h> CREATOR = new d3h((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public t9h(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 3, this.b, i | 1);
        o8i.s(parcel, r);
    }
}
