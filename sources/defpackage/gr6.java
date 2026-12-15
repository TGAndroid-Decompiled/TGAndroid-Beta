package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gr6 extends c4 {
    public static final Parcelable.Creator<gr6> CREATOR = new lee((byte) 22);
    public final String a;

    public gr6(String str) {
        n7f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.s(parcel, r);
    }
}
