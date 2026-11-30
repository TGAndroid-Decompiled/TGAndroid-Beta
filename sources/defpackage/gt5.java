package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gt5 extends c4 {
    public static final Parcelable.Creator<gt5> CREATOR = new i9f((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u2f.s(parcel, r);
    }
}
