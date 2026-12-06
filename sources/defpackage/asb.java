package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class asb extends c4 {
    public static final Parcelable.Creator<asb> CREATOR = new eed((byte) 0);
    public final int a;
    public List b;

    public asb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.p(parcel, 2, this.b);
        u6f.s(parcel, r);
    }
}
