package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class vnd extends c4 {
    public static final Parcelable.Creator<vnd> CREATOR = new bdf((byte) 0);
    public final int a;
    public List b;

    public vnd(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.p(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
