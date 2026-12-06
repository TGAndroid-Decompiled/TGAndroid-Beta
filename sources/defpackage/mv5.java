package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mv5 extends c4 {
    public static final Parcelable.Creator<mv5> CREATOR = new fdf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u6f.s(parcel, r);
    }
}
