package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class n6e extends c4 {
    public static final Parcelable.Creator<n6e> CREATOR = new wzd((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public n6e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i | 1);
        u3f.s(parcel, r);
    }
}
