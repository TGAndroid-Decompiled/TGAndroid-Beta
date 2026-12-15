package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class c7e extends c4 {
    public static final Parcelable.Creator<c7e> CREATOR = new i5e((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public c7e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
