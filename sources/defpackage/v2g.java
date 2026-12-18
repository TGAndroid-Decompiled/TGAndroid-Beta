package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v2g extends c4 {
    public static final Parcelable.Creator<v2g> CREATOR = new x5g((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static v2g b(re3 re3Var) {
        ?? obj = new Object();
        le0 le0Var = (le0) re3Var.b;
        obj.a = le0Var.a;
        obj.b = le0Var.b;
        obj.e = le0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        hkf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        hkf.s(parcel, r);
    }
}
