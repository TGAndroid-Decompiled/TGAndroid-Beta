package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k58 extends c4 {
    public static final Parcelable.Creator<k58> CREATOR = new vcd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
