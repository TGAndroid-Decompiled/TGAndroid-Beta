package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class fob extends c4 {
    public static final Parcelable.Creator<fob> CREATOR = new had((byte) 0);
    public final int a;
    public List b;

    public fob(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.p(parcel, 2, this.b);
        u2f.s(parcel, r);
    }
}
