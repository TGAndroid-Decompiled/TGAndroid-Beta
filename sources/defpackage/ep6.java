package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ep6 extends c4 {
    public static final Parcelable.Creator<ep6> CREATOR = new sjh((byte) 10);
    public String a;
    public fp6 b;
    public qme c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.k(parcel, 5, this.c, i);
        wwh.s(parcel, r);
    }
}
