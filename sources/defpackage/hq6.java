package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hq6 extends c4 {
    public static final Parcelable.Creator<hq6> CREATOR = new fce((byte) 22);
    public final String a;

    public hq6(String str) {
        f5f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.s(parcel, r);
    }
}
