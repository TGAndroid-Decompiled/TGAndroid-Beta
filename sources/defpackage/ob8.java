package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ob8 extends c4 {
    public static final Parcelable.Creator<ob8> CREATOR = new f7g((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
