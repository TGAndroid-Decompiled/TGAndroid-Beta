package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rg0 extends c4 {
    public static final Parcelable.Creator<rg0> CREATOR = new o4h((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.s(parcel, r);
    }
}
