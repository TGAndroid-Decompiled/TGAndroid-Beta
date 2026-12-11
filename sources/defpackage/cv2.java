package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cv2 extends c4 {
    public static final Parcelable.Creator<cv2> CREATOR = new eve((byte) 24);
    public final pu9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public cv2(pu9 pu9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = pu9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.g(parcel, 4, this.d);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        i7f.g(parcel, 6, this.f);
        i7f.s(parcel, r);
    }
}
