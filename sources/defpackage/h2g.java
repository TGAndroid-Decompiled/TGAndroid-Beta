package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h2g extends c4 {
    public static final Parcelable.Creator<h2g> CREATOR = new r37((byte) 21);
    public final String a;

    public h2g(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
