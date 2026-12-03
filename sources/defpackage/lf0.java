package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lf0 extends c4 {
    public static final Parcelable.Creator<lf0> CREATOR = new dgd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        v4f.m(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
