package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cdf extends c4 {
    public static final Parcelable.Creator<cdf> CREATOR = new s7f((byte) 19);
    public final boolean a;

    public cdf(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.s(parcel, r);
    }
}
