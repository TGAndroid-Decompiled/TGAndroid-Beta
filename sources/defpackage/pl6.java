package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pl6 extends c4 {
    public static final Parcelable.Creator<pl6> CREATOR = new d6e((byte) 22);
    public final String a;

    public pl6(String str) {
        vye.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.s(parcel, r);
    }
}
