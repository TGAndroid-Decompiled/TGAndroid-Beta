package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class c2e extends c4 {
    public static final Parcelable.Creator<c2e> CREATOR = new wzd((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public c2e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
