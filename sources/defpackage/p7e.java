package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class p7e extends c4 {
    public static final Parcelable.Creator<p7e> CREATOR = new z0e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public p7e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i | 1);
        v4f.s(parcel, r);
    }
}
