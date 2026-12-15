package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nkd extends c4 {
    public static final Parcelable.Creator<nkd> CREATOR = new fpd((byte) 13);
    public final String a;

    public nkd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
