package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bcf extends c4 {
    public static final Parcelable.Creator<bcf> CREATOR = new oa7((byte) 22);
    public final int a;
    public final String b;
    public final int c;

    public bcf(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
