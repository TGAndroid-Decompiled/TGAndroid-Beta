package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class br6 extends c4 {
    public static final Parcelable.Creator<br6> CREATOR = new xde((byte) 22);
    public final String a;

    public br6(String str) {
        z6f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
