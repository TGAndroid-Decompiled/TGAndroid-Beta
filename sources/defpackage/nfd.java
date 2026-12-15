package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nfd extends c4 {
    public static final Parcelable.Creator<nfd> CREATOR = new q37((byte) 21);
    public final String a;

    public nfd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
