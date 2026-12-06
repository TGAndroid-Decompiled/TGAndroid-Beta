package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r98 extends c4 {
    public static final Parcelable.Creator<r98> CREATOR = new yhd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
