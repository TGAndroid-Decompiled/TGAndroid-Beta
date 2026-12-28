package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pxe extends c4 {
    public static final Parcelable.Creator<pxe> CREATOR = new f7g((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 1, 4);
        parcel.writeInt(i2);
        wwh.l(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
