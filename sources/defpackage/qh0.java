package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qh0 extends c4 {
    public static final Parcelable.Creator<qh0> CREATOR = new faf((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
