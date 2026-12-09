package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cnf extends c4 {
    public static final Parcelable.Creator<cnf> CREATOR = new ydf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final vze c;

    public cnf(int i, ArrayList arrayList, vze vzeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = vzeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.p(parcel, 2, this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.s(parcel, r);
    }
}
