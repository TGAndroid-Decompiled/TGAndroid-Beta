package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pf0 extends c4 {
    public static final Parcelable.Creator<pf0> CREATOR = new z9e((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.s(parcel, r);
    }
}
