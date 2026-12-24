package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jnc extends c4 {
    public static final Parcelable.Creator<jnc> CREATOR = new sxd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
