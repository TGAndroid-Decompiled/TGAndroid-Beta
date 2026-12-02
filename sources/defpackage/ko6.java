package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ko6 extends c4 {
    public static final Parcelable.Creator<ko6> CREATOR = new z9e((byte) 22);
    public final String a;

    public ko6(String str) {
        v2f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
