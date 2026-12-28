package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class otg extends c4 {
    public static final Parcelable.Creator<otg> CREATOR = new urg((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public otg(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
