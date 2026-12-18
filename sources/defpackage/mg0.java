package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mg0 extends c4 {
    public static final Parcelable.Creator<mg0> CREATOR = new roe((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.s(parcel, r);
    }
}
