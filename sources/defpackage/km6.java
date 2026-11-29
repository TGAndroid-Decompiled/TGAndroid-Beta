package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class km6 extends c4 {
    public static final Parcelable.Creator<km6> CREATOR = new q6e((byte) 22);
    public final String a;

    public km6(String str) {
        hze.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
