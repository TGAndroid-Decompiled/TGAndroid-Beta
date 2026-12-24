package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rxd extends c4 {
    public static final Parcelable.Creator<rxd> CREATOR = new d2e((byte) 13);
    public final String a;

    public rxd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.s(parcel, r);
    }
}
