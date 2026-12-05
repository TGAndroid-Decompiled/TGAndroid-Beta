package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uu2 extends c4 {
    public static final Parcelable.Creator<uu2> CREATOR = new oue((byte) 24);
    public final rt9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public uu2(rt9 rt9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = rt9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.g(parcel, 4, this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q6f.g(parcel, 6, this.f);
        q6f.s(parcel, r);
    }
}
