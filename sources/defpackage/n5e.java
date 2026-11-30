package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class n5e extends c4 {
    public static final Parcelable.Creator<n5e> CREATOR = new xyd((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public n5e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i | 1);
        u2f.s(parcel, r);
    }
}
