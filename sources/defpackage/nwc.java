package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nwc extends c4 {
    public static final Parcelable.Creator<nwc> CREATOR = new c8f((byte) 9);
    public String a;
    public String b;
    public rub c;
    public tdc d;
    public tdc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.k(parcel, 4, this.c, i);
        m1f.k(parcel, 5, this.d, i);
        m1f.k(parcel, 6, this.e, i);
        m1f.s(parcel, r);
    }
}
