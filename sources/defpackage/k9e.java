package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class k9e extends c4 {
    public static final Parcelable.Creator<k9e> CREATOR = new u2e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public k9e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 3, this.b, i | 1);
        u6f.s(parcel, r);
    }
}
