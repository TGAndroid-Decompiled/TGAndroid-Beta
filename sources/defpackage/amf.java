package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class amf extends c4 {
    public static final Parcelable.Creator<amf> CREATOR = new cpf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static amf b(cn3 cn3Var) {
        ?? obj = new Object();
        rc0 rc0Var = (rc0) cn3Var.b;
        obj.a = rc0Var.a;
        obj.b = rc0Var.b;
        obj.e = rc0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = this.a;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        u2f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        u2f.s(parcel, r);
    }
}
