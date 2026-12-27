package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class noh extends c4 {
    public static final Parcelable.Creator<noh> CREATOR = new qrh((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static noh b(t63 t63Var) {
        ?? obj = new Object();
        jf0 jf0Var = (jf0) t63Var.b;
        obj.a = jf0Var.a;
        obj.b = jf0Var.b;
        obj.e = jf0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        g6h.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeInt(i5);
        g6h.s(parcel, r);
    }
}
