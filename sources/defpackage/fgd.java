package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fgd extends c4 {
    public static final Parcelable.Creator<fgd> CREATOR = new eed((byte) 12);
    public final int a;
    public final wu2 b;
    public final ogd c;

    public fgd(int i, wu2 wu2Var, ogd ogdVar) {
        this.a = i;
        this.b = wu2Var;
        this.c = ogdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 2, this.b, i);
        u6f.k(parcel, 3, this.c, i);
        u6f.s(parcel, r);
    }
}
