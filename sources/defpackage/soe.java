package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class soe extends c4 {
    public static final Parcelable.Creator<soe> CREATOR = new roe((byte) 8);
    public final String a;

    public soe(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
