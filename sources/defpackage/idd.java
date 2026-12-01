package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class idd extends c4 {
    public static final Parcelable.Creator<idd> CREATOR = new hbd((byte) 12);
    public final int a;
    public final zt2 b;
    public final rdd c;

    public idd(int i, zt2 zt2Var, rdd rddVar) {
        this.a = i;
        this.b = zt2Var;
        this.c = rddVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 2, this.b, i);
        u3f.k(parcel, 3, this.c, i);
        u3f.s(parcel, r);
    }
}
