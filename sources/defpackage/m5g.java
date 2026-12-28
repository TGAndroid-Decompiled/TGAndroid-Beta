package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m5g extends c4 {
    public static final Parcelable.Creator<m5g> CREATOR = new l3g((byte) 12);
    public final int a;
    public final vu2 b;
    public final x5g c;

    public m5g(int i, vu2 vu2Var, x5g x5gVar) {
        this.a = i;
        this.b = vu2Var;
        this.c = x5gVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 2, this.b, i);
        wwh.k(parcel, 3, this.c, i);
        wwh.s(parcel, r);
    }
}
