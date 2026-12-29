package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class jd8 extends c4 {
    public static final Parcelable.Creator<jd8> CREATOR = new zag((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        n0i.b(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
