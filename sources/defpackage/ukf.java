package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ukf extends c4 {
    public static final Parcelable.Creator<ukf> CREATOR = new wnf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static ukf b(wn3 wn3Var) {
        ?? obj = new Object();
        rd0 rd0Var = (rd0) wn3Var.b;
        obj.a = rd0Var.a;
        obj.b = rd0Var.b;
        obj.e = rd0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        m1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        m1f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        m1f.s(parcel, r);
    }
}
