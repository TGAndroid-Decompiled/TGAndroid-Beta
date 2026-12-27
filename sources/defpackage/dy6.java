package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dy6 extends c4 {
    public static final Parcelable.Creator<dy6> CREATOR = new mag((byte) 22);
    public final String a;

    public dy6(String str) {
        g4h.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
