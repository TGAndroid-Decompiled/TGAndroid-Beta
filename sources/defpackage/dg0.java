package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dg0 extends c4 {
    public static final Parcelable.Creator<dg0> CREATOR = new eve((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
