package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ugf extends c4 {
    public static final Parcelable.Creator<ugf> CREATOR = new q7f((byte) 18);
    public final int a;
    public final ArrayList b;
    public final nte c;

    public ugf(int i, ArrayList arrayList, nte nteVar) {
        this.a = i;
        this.b = arrayList;
        this.c = nteVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.p(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.s(parcel, r);
    }
}
