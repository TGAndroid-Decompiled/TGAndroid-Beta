package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bp6 extends c4 {
    public static final Parcelable.Creator<bp6> CREATOR = new tbe((byte) 22);
    public final String a;

    public bp6(String str) {
        r4f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.s(parcel, r);
    }
}
