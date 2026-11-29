package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cod extends c4 {
    public static final Parcelable.Creator<cod> CREATOR = new iod((byte) 0);
    public final int a;

    public cod(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.s(parcel, r);
    }
}
