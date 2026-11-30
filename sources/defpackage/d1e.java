package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class d1e extends c4 {
    public static final Parcelable.Creator<d1e> CREATOR = new xyd((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public d1e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
