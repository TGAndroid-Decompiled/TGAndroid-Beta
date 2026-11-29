package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dyd extends c4 {
    public static final Parcelable.Creator<dyd> CREATOR = new rxd((byte) 1);
    public final int a;
    public final int b;

    public dyd(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
