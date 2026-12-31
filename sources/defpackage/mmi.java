package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mmi extends e4 {
    public static final Parcelable.Creator<mmi> CREATOR = new kdi((byte) 18);
    public final int a;
    public final ArrayList b;
    public final izh c;

    public mmi(int i, ArrayList arrayList, izh izhVar) {
        this.a = i;
        this.b = arrayList;
        this.c = izhVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.p(parcel, 2, this.b);
        o8i.k(parcel, 3, this.c, i);
        o8i.s(parcel, r);
    }
}
