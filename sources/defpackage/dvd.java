package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dvd extends c4 {
    public static final Parcelable.Creator<dvd> CREATOR = new pzd((byte) 13);
    public final String a;

    public dvd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
