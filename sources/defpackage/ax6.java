package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ax6 extends c4 {
    public static final Parcelable.Creator<ax6> CREATOR = new roe((byte) 22);
    public final String a;

    public ax6(String str) {
        mif.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.s(parcel, r);
    }
}
