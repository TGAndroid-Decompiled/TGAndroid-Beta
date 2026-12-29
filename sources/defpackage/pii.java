package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pii extends c4 {
    public static final Parcelable.Creator<pii> CREATOR = new rli((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static pii b(cl2 cl2Var) {
        ?? obj = new Object();
        qe0 qe0Var = (qe0) cl2Var.b;
        obj.a = qe0Var.a;
        obj.b = qe0Var.b;
        obj.e = qe0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        n0i.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        n0i.q(parcel, 6, 4);
        parcel.writeInt(i5);
        n0i.s(parcel, r);
    }
}
