package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class nke extends c4 {
    public static final Parcelable.Creator<nke> CREATOR = new hie((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public nke(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
