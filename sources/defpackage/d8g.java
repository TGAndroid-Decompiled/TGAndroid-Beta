package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class d8g extends c4 {
    public static final Parcelable.Creator<d8g> CREATOR = new n1g((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public d8g(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 3, this.b, i | 1);
        g6h.s(parcel, r);
    }
}
