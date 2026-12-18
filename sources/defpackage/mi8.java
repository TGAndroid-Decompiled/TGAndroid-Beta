package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mi8 extends c4 {
    public static final Parcelable.Creator<mi8> CREATOR = new evd((byte) 13);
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
