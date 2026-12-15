package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tb8 extends c4 {
    public static final Parcelable.Creator<tb8> CREATOR = new okd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = this.a;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
