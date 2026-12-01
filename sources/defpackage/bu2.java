package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bu2 extends c4 {
    public static final Parcelable.Creator<bu2> CREATOR = new zre((byte) 24);
    public final ur9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public bu2(ur9 ur9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = ur9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.g(parcel, 4, this.d);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        x3f.g(parcel, 6, this.f);
        x3f.s(parcel, r);
    }
}
