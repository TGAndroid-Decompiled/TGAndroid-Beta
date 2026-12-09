package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class h5e extends c4 {
    public static final Parcelable.Creator<h5e> CREATOR = new n3e((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public h5e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
