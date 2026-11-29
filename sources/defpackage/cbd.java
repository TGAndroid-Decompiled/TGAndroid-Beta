package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cbd extends c4 {
    public static final Parcelable.Creator<cbd> CREATOR = new b9d((byte) 12);
    public final int a;
    public final cu2 b;
    public final lbd c;

    public cbd(int i, cu2 cu2Var, lbd lbdVar) {
        this.a = i;
        this.b = cu2Var;
        this.c = lbdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 2, this.b, i);
        m1f.k(parcel, 3, this.c, i);
        m1f.s(parcel, r);
    }
}
