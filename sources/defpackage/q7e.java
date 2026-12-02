package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class q7e extends c4 {
    public static final Parcelable.Creator<q7e> CREATOR = new a1e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public q7e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i | 1);
        w4f.s(parcel, r);
    }
}
