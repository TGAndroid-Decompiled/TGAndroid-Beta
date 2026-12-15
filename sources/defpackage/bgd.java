package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bgd extends c4 {
    public static final Parcelable.Creator<bgd> CREATOR = new r37((byte) 25);
    public final String a;

    public bgd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
