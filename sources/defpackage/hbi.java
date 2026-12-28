package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class hbi extends c4 {
    public static final Parcelable.Creator<hbi> CREATOR = new d2i((byte) 18);
    public final int a;
    public final ArrayList b;
    public final aoh c;

    public hbi(int i, ArrayList arrayList, aoh aohVar) {
        this.a = i;
        this.b = arrayList;
        this.c = aohVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.p(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.s(parcel, r);
    }
}
