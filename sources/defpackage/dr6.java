package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dr6 extends c4 {
    public static final Parcelable.Creator<dr6> CREATOR = new hee((byte) 22);
    public final String a;

    public dr6(String str) {
        j7f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.s(parcel, r);
    }
}
