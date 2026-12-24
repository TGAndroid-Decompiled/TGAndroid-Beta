package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jh0 extends c4 {
    public static final Parcelable.Creator<jh0> CREATOR = new z8e((byte) 20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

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
        int i5 = this.d;
        umf.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        umf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.l(parcel, 9, this.n);
        umf.s(parcel, r);
    }
}
