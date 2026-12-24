package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ky6 extends c4 {
    public static final Parcelable.Creator<ky6> CREATOR = new gre((byte) 22);
    public final String a;

    public ky6(String str) {
        zkf.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
