package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ph0 extends c4 {
    public static final Parcelable.Creator<ph0> CREATOR = new vbh((byte) 5);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
