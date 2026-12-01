package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rn6 extends c4 {
    public static final Parcelable.Creator<rn6> CREATOR = new z8e((byte) 22);
    public final String a;

    public rn6(String str) {
        w1f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
