package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class e7e extends c4 {
    public static final Parcelable.Creator<e7e> CREATOR = new y4e((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public e7e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
