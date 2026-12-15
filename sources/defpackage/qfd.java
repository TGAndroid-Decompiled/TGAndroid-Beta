package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qfd extends c4 {
    public static final Parcelable.Creator<qfd> CREATOR = new n37((byte) 25);
    public final String a;

    public qfd(String str) {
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
