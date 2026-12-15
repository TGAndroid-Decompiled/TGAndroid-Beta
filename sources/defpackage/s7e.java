package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class s7e extends c4 {
    public static final Parcelable.Creator<s7e> CREATOR = new m5e((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public s7e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
