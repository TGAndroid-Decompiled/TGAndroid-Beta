package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kd8 extends c4 {
    public static final Parcelable.Creator<kd8> CREATOR = new ynd((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
