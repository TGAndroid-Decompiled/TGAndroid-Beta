package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class if0 extends c4 {
    public static final Parcelable.Creator<if0> CREATOR = new ase((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        int i2 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        y3f.s(parcel, r);
    }
}
