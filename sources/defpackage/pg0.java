package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pg0 extends c4 {
    public static final Parcelable.Creator<pg0> CREATOR = new s7f((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
