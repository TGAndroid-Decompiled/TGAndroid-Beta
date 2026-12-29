package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bwg extends c4 {
    public static final Parcelable.Creator<bwg> CREATOR = new pvg((byte) 1);
    public final int a;
    public final int b;

    public bwg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.s(parcel, r);
    }
}
