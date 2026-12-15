package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class ace extends c4 {
    public static final Parcelable.Creator<ace> CREATOR = new k5e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public ace(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i | 1);
        o9f.s(parcel, r);
    }
}
