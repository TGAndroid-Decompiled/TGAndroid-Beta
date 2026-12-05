package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rpf extends c4 {
    public static final Parcelable.Creator<rpf> CREATOR = new tsf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static rpf b(oo3 oo3Var) {
        ?? obj = new Object();
        pd0 pd0Var = (pd0) oo3Var.b;
        obj.a = pd0Var.a;
        obj.b = pd0Var.b;
        obj.e = pd0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        q6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        q6f.s(parcel, r);
    }
}
