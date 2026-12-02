package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tu2 extends c4 {
    public static final Parcelable.Creator<tu2> CREATOR = new zse((byte) 24);
    public final ms9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public tu2(ms9 ms9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = ms9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.g(parcel, 4, this.d);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        w4f.g(parcel, 6, this.f);
        w4f.s(parcel, r);
    }
}
