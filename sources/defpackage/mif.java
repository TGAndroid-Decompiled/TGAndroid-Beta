package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mif extends c4 {
    public static final Parcelable.Creator<mif> CREATOR = new i9f((byte) 18);
    public final int a;
    public final ArrayList b;
    public final gve c;

    public mif(int i, ArrayList arrayList, gve gveVar) {
        this.a = i;
        this.b = arrayList;
        this.c = gveVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.p(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.s(parcel, r);
    }
}
