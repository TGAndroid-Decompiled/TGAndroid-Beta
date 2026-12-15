package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ub8 extends c4 {
    public static final Parcelable.Creator<ub8> CREATOR = new okd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o9f.b(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
