package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ccd extends c4 {
    public static final Parcelable.Creator<ccd> CREATOR = new had((byte) 11);
    public final int a;
    public final pcd b;

    public ccd(int i, pcd pcdVar) {
        this.a = i;
        this.b = pcdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 2, this.b, i);
        u2f.s(parcel, r);
    }
}
