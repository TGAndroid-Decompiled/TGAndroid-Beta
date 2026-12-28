package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dy5 extends c4 {
    public static final Parcelable.Creator<dy5> CREATOR = new d2i((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        wwh.s(parcel, r);
    }
}
