package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vo6 extends c4 {
    public static final Parcelable.Creator<vo6> CREATOR = new obe((byte) 22);
    public final String a;

    public vo6(String str) {
        n4f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
