package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class my5 extends c4 {
    public static final Parcelable.Creator<my5> CREATOR = new mag((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public my5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
