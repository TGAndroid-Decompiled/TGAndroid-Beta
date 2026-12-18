package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ig0 extends c4 {
    public static final Parcelable.Creator<ig0> CREATOR = new k6e((byte) 20);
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
        int i5 = this.d;
        hkf.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        hkf.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        hkf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.l(parcel, 9, this.n);
        hkf.s(parcel, r);
    }
}
