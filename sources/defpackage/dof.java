package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dof extends c4 {
    public static final Parcelable.Creator<dof> CREATOR = new frf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static dof b(no3 no3Var) {
        ?? obj = new Object();
        od0 od0Var = (od0) no3Var.b;
        obj.a = od0Var.a;
        obj.b = od0Var.b;
        obj.e = od0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        w4f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        w4f.s(parcel, r);
    }
}
