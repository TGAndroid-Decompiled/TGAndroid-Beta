package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dtd extends c4 {
    public static final Parcelable.Creator<dtd> CREATOR = new wa7((byte) 25);
    public final String a;

    public dtd(String str) {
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
