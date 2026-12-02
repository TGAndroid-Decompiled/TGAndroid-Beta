package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kf0 extends c4 {
    public static final Parcelable.Creator<kf0> CREATOR = new egd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        w4f.m(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
