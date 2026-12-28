package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gsg extends c4 {
    public static final Parcelable.Creator<gsg> CREATOR = new urg((byte) 1);
    public final int a;
    public final int b;

    public gsg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.s(parcel, r);
    }
}
