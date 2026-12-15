package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nx5 extends c4 {
    public static final Parcelable.Creator<nx5> CREATOR = new uff((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        o9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o9f.s(parcel, r);
    }
}
