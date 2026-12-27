package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b7g extends c4 {
    public static final Parcelable.Creator<b7g> CREATOR = new n1g((byte) 23);
    public final int a;
    public final ArrayList b;

    public b7g(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.p(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
