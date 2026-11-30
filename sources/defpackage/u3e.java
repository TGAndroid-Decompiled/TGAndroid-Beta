package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class u3e extends c4 {
    public static final Parcelable.Creator<u3e> CREATOR = new exd((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public u3e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i | 1);
        a1f.s(parcel, r);
    }
}
