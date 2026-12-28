package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v0h extends c4 {
    public static final Parcelable.Creator<v0h> CREATOR = new u0h((byte) 8);
    public final String a;

    public v0h(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.s(parcel, r);
    }
}
