package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class t5e extends c4 {
    public static final Parcelable.Creator<t5e> CREATOR = new n3e((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public t5e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
