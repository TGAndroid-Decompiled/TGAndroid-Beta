package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ucd extends c4 {
    public static final Parcelable.Creator<ucd> CREATOR = new lhd((byte) 13);
    public final String a;

    public ucd(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.s(parcel, r);
    }
}
