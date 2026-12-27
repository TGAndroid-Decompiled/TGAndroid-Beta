package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p28 extends c4 {
    public static final Parcelable.Creator<p28> CREATOR = new qrh((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public p28(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.l(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
