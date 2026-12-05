package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mf0 extends c4 {
    public static final Parcelable.Creator<mf0> CREATOR = new htd((byte) 20);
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
        int i5 = this.d;
        q6f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        q6f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        q6f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.l(parcel, 9, this.n);
        q6f.s(parcel, r);
    }
}
