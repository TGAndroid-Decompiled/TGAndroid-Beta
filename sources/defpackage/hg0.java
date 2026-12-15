package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hg0 extends c4 {
    public static final Parcelable.Creator<hg0> CREATOR = new xwe((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        int i2 = this.c;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9f.s(parcel, r);
    }
}
