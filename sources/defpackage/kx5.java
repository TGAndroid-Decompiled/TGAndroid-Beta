package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kx5 extends c4 {
    public static final Parcelable.Creator<kx5> CREATOR = new iff((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9f.s(parcel, r);
    }
}
