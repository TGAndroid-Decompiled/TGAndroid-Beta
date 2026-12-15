package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new hee((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.s(parcel, r);
    }
}
