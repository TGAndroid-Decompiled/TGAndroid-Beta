package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vf0 extends c4 {
    public static final Parcelable.Creator<vf0> CREATOR = new tbe((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.s(parcel, r);
    }
}
