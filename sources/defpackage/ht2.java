package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ht2 extends c4 {
    public static final Parcelable.Creator<ht2> CREATOR = new fpe((byte) 24);
    public final lp9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ht2(lp9 lp9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = lp9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.g(parcel, 4, this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        a1f.g(parcel, 6, this.f);
        a1f.s(parcel, r);
    }
}
