package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ff0 extends c4 {
    public static final Parcelable.Creator<ff0> CREATOR = new ase((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
