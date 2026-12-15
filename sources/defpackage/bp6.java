package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bp6 extends c4 {
    public static final Parcelable.Creator<bp6> CREATOR = new jxe((byte) 10);
    public String a;
    public cp6 b;
    public y1c c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.k(parcel, 5, this.c, i);
        o9f.s(parcel, r);
    }
}
