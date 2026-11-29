package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gk6 extends c4 {
    public static final Parcelable.Creator<gk6> CREATOR = new rpe((byte) 10);
    public String a;
    public hk6 b;
    public rub c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.k(parcel, 5, this.c, i);
        m1f.s(parcel, r);
    }
}
