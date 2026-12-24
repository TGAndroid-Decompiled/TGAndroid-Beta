package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nh0 extends c4 {
    public static final Parcelable.Creator<nh0> CREATOR = new gre((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
