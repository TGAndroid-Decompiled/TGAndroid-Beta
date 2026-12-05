package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class trb extends c4 {
    public static final Parcelable.Creator<trb> CREATOR = new ydd((byte) 0);
    public final int a;
    public List b;

    public trb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.p(parcel, 2, this.b);
        q6f.s(parcel, r);
    }
}
