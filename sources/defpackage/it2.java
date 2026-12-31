package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class it2 extends e4 {
    public static final Parcelable.Creator<it2> CREATOR = new avh((byte) 24);
    public final uq9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public it2(uq9 uq9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = uq9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.g(parcel, 4, this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        o8i.g(parcel, 6, this.f);
        o8i.s(parcel, r);
    }
}
