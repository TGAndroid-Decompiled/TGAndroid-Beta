package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u1f extends c4 {
    public static final Parcelable.Creator<u1f> CREATOR = new roe((byte) 18);
    public final int a;

    public u1f(int i) {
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
