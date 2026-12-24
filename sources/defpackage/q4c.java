package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class q4c extends c4 {
    public static final Parcelable.Creator<q4c> CREATOR = new vtd((byte) 0);
    public final int a;
    public List b;

    public q4c(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.p(parcel, 2, this.b);
        umf.s(parcel, r);
    }
}
