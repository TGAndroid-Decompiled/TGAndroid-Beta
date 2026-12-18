package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sxd extends c4 {
    public static final Parcelable.Creator<sxd> CREATOR = new evd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public sxd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
