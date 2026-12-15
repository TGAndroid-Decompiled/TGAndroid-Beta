package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class er6 extends c4 {
    public static final Parcelable.Creator<er6> CREATOR = new jee((byte) 22);
    public final String a;

    public er6(String str) {
        l7f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
