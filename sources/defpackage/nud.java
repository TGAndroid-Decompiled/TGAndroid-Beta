package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nud extends c4 {
    public static final Parcelable.Creator<nud> CREATOR = new msd((byte) 12);
    public final int a;
    public final tx2 b;
    public final yud c;

    public nud(int i, tx2 tx2Var, yud yudVar) {
        this.a = i;
        this.b = tx2Var;
        this.c = yudVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 2, this.b, i);
        nlf.k(parcel, 3, this.c, i);
        nlf.s(parcel, r);
    }
}
