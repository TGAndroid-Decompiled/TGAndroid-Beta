package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u5e extends c4 {
    public static final Parcelable.Creator<u5e> CREATOR = new pzd((byte) 27);
    public final int a;

    public u5e(int i) {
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
