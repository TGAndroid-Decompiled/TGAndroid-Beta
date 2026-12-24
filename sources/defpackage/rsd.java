package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rsd extends c4 {
    public static final Parcelable.Creator<rsd> CREATOR = new wa7((byte) 21);
    public final String a;

    public rsd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
