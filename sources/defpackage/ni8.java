package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ni8 extends c4 {
    public static final Parcelable.Creator<ni8> CREATOR = new evd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        hkf.b(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
