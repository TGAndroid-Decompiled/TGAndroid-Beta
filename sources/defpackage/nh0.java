package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nh0 extends c4 {
    public static final Parcelable.Creator<nh0> CREATOR = new xpe((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.s(parcel, r);
    }
}
