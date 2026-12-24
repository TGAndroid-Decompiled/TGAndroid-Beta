package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class oae extends c4 {
    public static final Parcelable.Creator<oae> CREATOR = new u8e((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public oae(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.s(parcel, r);
    }
}
