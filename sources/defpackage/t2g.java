package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t2g extends c4 {
    public static final Parcelable.Creator<t2g> CREATOR = new r37((byte) 25);
    public final String a;

    public t2g(String str) {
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
