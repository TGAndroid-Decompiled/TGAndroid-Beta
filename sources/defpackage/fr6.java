package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fr6 extends c4 {
    public static final Parcelable.Creator<fr6> CREATOR = new u0h((byte) 22);
    public final String a;

    public fr6(String str) {
        dvh.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
