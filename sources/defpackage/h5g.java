package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h5g extends c4 {
    public static final Parcelable.Creator<h5g> CREATOR = new j8g((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static h5g b(b73 b73Var) {
        ?? obj = new Object();
        lf0 lf0Var = (lf0) b73Var.b;
        obj.a = lf0Var.a;
        obj.b = lf0Var.b;
        obj.e = lf0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        umf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        umf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        umf.s(parcel, r);
    }
}
