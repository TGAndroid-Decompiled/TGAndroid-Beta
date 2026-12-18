package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jtd extends c4 {
    public static final Parcelable.Creator<jtd> CREATOR = new ird((byte) 12);
    public final int a;
    public final sw2 b;
    public final utd c;

    public jtd(int i, sw2 sw2Var, utd utdVar) {
        this.a = i;
        this.b = sw2Var;
        this.c = utdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 2, this.b, i);
        hkf.k(parcel, 3, this.c, i);
        hkf.s(parcel, r);
    }
}
