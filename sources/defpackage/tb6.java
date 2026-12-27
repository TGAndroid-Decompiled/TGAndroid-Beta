package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tb6 extends c4 {
    public static final Parcelable.Creator<tb6> CREATOR = new gsf((byte) 22);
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
