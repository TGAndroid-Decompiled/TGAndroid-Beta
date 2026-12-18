package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uoe extends c4 {
    public static final Parcelable.Creator<uoe> CREATOR = new roe((byte) 11);
    public final int a;

    public uoe(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.s(parcel, r);
    }
}
