package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bu2 extends c4 {
    public static final Parcelable.Creator<bu2> CREATOR = new wre((byte) 24);
    public final rr9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public bu2(rr9 rr9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = rr9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.g(parcel, 4, this.d);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u3f.g(parcel, 6, this.f);
        u3f.s(parcel, r);
    }
}
