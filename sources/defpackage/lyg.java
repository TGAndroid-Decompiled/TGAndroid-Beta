package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class lyg extends c4 {
    public static final Parcelable.Creator<lyg> CREATOR = new urg((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public lyg(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i | 1);
        wwh.s(parcel, r);
    }
}
