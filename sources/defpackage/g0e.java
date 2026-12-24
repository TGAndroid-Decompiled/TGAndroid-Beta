package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g0e extends c4 {
    public static final Parcelable.Creator<g0e> CREATOR = new sxd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public g0e(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
