package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iq6 extends c4 {
    public static final Parcelable.Creator<iq6> CREATOR = new mce((byte) 22);
    public final String a;

    public iq6(String str) {
        o5f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
