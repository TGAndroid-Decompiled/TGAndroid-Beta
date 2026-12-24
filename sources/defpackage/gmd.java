package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gmd extends c4 {
    public static final Parcelable.Creator<gmd> CREATOR = new fkd((byte) 12);
    public final int a;
    public final kv2 b;
    public final pmd c;

    public gmd(int i, kv2 kv2Var, pmd pmdVar) {
        this.a = i;
        this.b = kv2Var;
        this.c = pmdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.k(parcel, 2, this.b, i);
        ucf.k(parcel, 3, this.c, i);
        ucf.s(parcel, r);
    }
}
