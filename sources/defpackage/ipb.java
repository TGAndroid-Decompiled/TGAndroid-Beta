package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ipb extends c4 {
    public static final Parcelable.Creator<ipb> CREATOR = new hbd((byte) 0);
    public final int a;
    public List b;

    public ipb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.p(parcel, 2, this.b);
        u3f.s(parcel, r);
    }
}
