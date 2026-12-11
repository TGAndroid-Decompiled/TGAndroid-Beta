package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rgd extends c4 {
    public static final Parcelable.Creator<rgd> CREATOR = new qed((byte) 12);
    public final int a;
    public final av2 b;
    public final ahd c;

    public rgd(int i, av2 av2Var, ahd ahdVar) {
        this.a = i;
        this.b = av2Var;
        this.c = ahdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 2, this.b, i);
        i7f.k(parcel, 3, this.c, i);
        i7f.s(parcel, r);
    }
}
