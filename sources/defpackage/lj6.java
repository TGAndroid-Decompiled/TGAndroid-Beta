package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lj6 extends c4 {
    public static final Parcelable.Creator<lj6> CREATOR = new fpe((byte) 10);
    public String a;
    public mj6 b;
    public fub c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.k(parcel, 5, this.c, i);
        a1f.s(parcel, r);
    }
}
