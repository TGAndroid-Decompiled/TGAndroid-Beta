package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cnf extends c4 {
    public static final Parcelable.Creator<cnf> CREATOR = new eqf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static cnf b(vn3 vn3Var) {
        ?? obj = new Object();
        bd0 bd0Var = (bd0) vn3Var.b;
        obj.a = bd0Var.a;
        obj.b = bd0Var.b;
        obj.e = bd0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        x3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        x3f.s(parcel, r);
    }
}
