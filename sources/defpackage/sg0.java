package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sg0 extends c4 {
    public static final Parcelable.Creator<sg0> CREATOR = new s7f((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        int i2 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        hkf.s(parcel, r);
    }
}
