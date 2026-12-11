package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class m5e extends c4 {
    public static final Parcelable.Creator<m5e> CREATOR = new g3e((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public m5e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
