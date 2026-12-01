package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class lpb extends c4 {
    public static final Parcelable.Creator<lpb> CREATOR = new kbd((byte) 0);
    public final int a;
    public List b;

    public lpb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.p(parcel, 2, this.b);
        x3f.s(parcel, r);
    }
}
