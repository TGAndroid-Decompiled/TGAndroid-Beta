package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mge extends c4 {
    public static final Parcelable.Creator<mge> CREATOR = new sjh((byte) 16);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
