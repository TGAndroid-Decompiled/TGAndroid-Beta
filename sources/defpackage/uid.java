package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uid extends c4 {
    public static final Parcelable.Creator<uid> CREATOR = new tgd((byte) 12);
    public final int a;
    public final mv2 b;
    public final fjd c;

    public uid(int i, mv2 mv2Var, fjd fjdVar) {
        this.a = i;
        this.b = mv2Var;
        this.c = fjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 2, this.b, i);
        o9f.k(parcel, 3, this.c, i);
        o9f.s(parcel, r);
    }
}
