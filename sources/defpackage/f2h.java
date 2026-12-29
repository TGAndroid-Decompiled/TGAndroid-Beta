package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class f2h extends c4 {
    public static final Parcelable.Creator<f2h> CREATOR = new pvg((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public f2h(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i | 1);
        n0i.s(parcel, r);
    }
}
