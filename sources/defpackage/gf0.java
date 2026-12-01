package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gf0 extends c4 {
    public static final Parcelable.Creator<gf0> CREATOR = new ase((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
