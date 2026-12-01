package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ldd extends c4 {
    public static final Parcelable.Creator<ldd> CREATOR = new kbd((byte) 12);
    public final int a;
    public final zt2 b;
    public final udd c;

    public ldd(int i, zt2 zt2Var, udd uddVar) {
        this.a = i;
        this.b = zt2Var;
        this.c = uddVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 2, this.b, i);
        x3f.k(parcel, 3, this.c, i);
        x3f.s(parcel, r);
    }
}
