package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jid extends c4 {
    public static final Parcelable.Creator<jid> CREATOR = new igd((byte) 12);
    public final int a;
    public final mv2 b;
    public final uid c;

    public jid(int i, mv2 mv2Var, uid uidVar) {
        this.a = i;
        this.b = mv2Var;
        this.c = uidVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 2, this.b, i);
        c9f.k(parcel, 3, this.c, i);
        c9f.s(parcel, r);
    }
}
