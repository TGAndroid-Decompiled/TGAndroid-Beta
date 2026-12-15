package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rfd extends c4 {
    public static final Parcelable.Creator<rfd> CREATOR = new t37((byte) 21);
    public final String a;

    public rfd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
