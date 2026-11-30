package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qad extends c4 {
    public static final Parcelable.Creator<qad> CREATOR = new p8d((byte) 12);
    public final int a;
    public final ft2 b;
    public final zad c;

    public qad(int i, ft2 ft2Var, zad zadVar) {
        this.a = i;
        this.b = ft2Var;
        this.c = zadVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.k(parcel, 3, this.c, i);
        a1f.s(parcel, r);
    }
}
