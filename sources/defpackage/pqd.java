package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pqd extends c4 {
    public static final Parcelable.Creator<pqd> CREATOR = new k97((byte) 25);
    public final String a;

    public pqd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
