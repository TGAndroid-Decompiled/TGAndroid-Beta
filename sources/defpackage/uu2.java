package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uu2 extends c4 {
    public static final Parcelable.Creator<uu2> CREATOR = new yse((byte) 24);
    public final ms9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public uu2(ms9 ms9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = ms9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.g(parcel, 4, this.d);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        v4f.g(parcel, 6, this.f);
        v4f.s(parcel, r);
    }
}
