package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class npb extends c4 {
    public static final Parcelable.Creator<npb> CREATOR = new lbd((byte) 0);
    public final int a;
    public List b;

    public npb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.p(parcel, 2, this.b);
        y3f.s(parcel, r);
    }
}
