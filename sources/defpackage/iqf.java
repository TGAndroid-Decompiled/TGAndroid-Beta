package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iqf extends c4 {
    public static final Parcelable.Creator<iqf> CREATOR = new ktf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static iqf b(wo3 wo3Var) {
        ?? obj = new Object();
        zd0 zd0Var = (zd0) wo3Var.b;
        obj.a = zd0Var.a;
        obj.b = zd0Var.b;
        obj.e = zd0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        i7f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        i7f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        i7f.s(parcel, r);
    }
}
