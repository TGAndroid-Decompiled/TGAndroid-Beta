package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qxd extends c4 {
    public static final Parcelable.Creator<qxd> CREATOR = new exd((byte) 1);
    public final int a;
    public final int b;

    public qxd(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
