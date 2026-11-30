package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a58 extends c4 {
    public static final Parcelable.Creator<a58> CREATOR = new jcd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
