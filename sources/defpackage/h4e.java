package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class h4e extends c4 {
    public static final Parcelable.Creator<h4e> CREATOR = new rxd((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public h4e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i | 1);
        m1f.s(parcel, r);
    }
}
