package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r36 extends c4 {
    public static final Parcelable.Creator<r36> CREATOR = new vbh((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        g6h.s(parcel, r);
    }
}
