package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class gqb extends c4 {
    public static final Parcelable.Creator<gqb> CREATOR = new kcd((byte) 0);
    public final int a;
    public List b;

    public gqb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.p(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
