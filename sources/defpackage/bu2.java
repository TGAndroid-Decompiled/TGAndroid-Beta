package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bu2 extends c4 {
    public static final Parcelable.Creator<bu2> CREATOR = new ase((byte) 24);
    public final wr9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public bu2(wr9 wr9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = wr9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.g(parcel, 4, this.d);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        y3f.g(parcel, 6, this.f);
        y3f.s(parcel, r);
    }
}
