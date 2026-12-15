package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class efd extends c4 {
    public static final Parcelable.Creator<efd> CREATOR = new n37((byte) 21);
    public final String a;

    public efd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
