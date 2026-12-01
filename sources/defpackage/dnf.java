package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dnf extends c4 {
    public static final Parcelable.Creator<dnf> CREATOR = new fqf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static dnf b(un3 un3Var) {
        ?? obj = new Object();
        bd0 bd0Var = (bd0) un3Var.b;
        obj.a = bd0Var.a;
        obj.b = bd0Var.b;
        obj.e = bd0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        y3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        y3f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        y3f.s(parcel, r);
    }
}
