package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class id8 extends c4 {
    public static final Parcelable.Creator<id8> CREATOR = new zag((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
