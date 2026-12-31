package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class to6 extends e4 {
    public static final Parcelable.Creator<to6> CREATOR = new cch((byte) 22);
    public final String a;

    public to6(String str) {
        z6i.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
