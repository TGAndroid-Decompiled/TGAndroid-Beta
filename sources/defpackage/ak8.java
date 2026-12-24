package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ak8 extends c4 {
    public static final Parcelable.Creator<ak8> CREATOR = new sxd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.b(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
