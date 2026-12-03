package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jo6 extends c4 {
    public static final Parcelable.Creator<jo6> CREATOR = new y9e((byte) 22);
    public final String a;

    public jo6(String str) {
        u2f.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.s(parcel, r);
    }
}
