package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pfd extends c4 {
    public static final Parcelable.Creator<pfd> CREATOR = new r37((byte) 21);
    public final String a;

    public pfd(String str) {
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
