package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class fub extends c4 {
    public static final Parcelable.Creator<fub> CREATOR = new igd((byte) 0);
    public final int a;
    public List b;

    public fub(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.p(parcel, 2, this.b);
        c9f.s(parcel, r);
    }
}
