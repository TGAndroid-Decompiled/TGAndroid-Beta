package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rg0 extends c4 {
    public static final Parcelable.Creator<rg0> CREATOR = new u0h((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.s(parcel, r);
    }
}
