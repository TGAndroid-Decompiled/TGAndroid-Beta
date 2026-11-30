package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class it2 extends c4 {
    public static final Parcelable.Creator<it2> CREATOR = new xqe((byte) 24);
    public final sq9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public it2(sq9 sq9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = sq9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.g(parcel, 4, this.d);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u2f.g(parcel, 6, this.f);
        u2f.s(parcel, r);
    }
}
