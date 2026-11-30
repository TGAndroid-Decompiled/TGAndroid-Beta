package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ikf extends c4 {
    public static final Parcelable.Creator<ikf> CREATOR = new knf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static ikf b(zm3 zm3Var) {
        ?? obj = new Object();
        rc0 rc0Var = (rc0) zm3Var.b;
        obj.a = rc0Var.a;
        obj.b = rc0Var.b;
        obj.e = rc0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        a1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        a1f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        a1f.s(parcel, r);
    }
}
