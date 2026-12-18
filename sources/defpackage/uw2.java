package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uw2 extends c4 {
    public static final Parcelable.Creator<uw2> CREATOR = new s7f((byte) 24);
    public final z2a a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public uw2(z2a z2aVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = z2aVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.g(parcel, 4, this.d);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        hkf.g(parcel, 6, this.f);
        hkf.s(parcel, r);
    }
}
