package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ivb extends c4 {
    public static final Parcelable.Creator<ivb> CREATOR = new xwe((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
