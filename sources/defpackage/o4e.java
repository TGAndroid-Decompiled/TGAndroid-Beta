package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class o4e extends c4 {
    public static final Parcelable.Creator<o4e> CREATOR = new u2e((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public o4e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
