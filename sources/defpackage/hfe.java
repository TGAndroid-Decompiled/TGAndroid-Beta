package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class hfe extends c4 {
    public static final Parcelable.Creator<hfe> CREATOR = new l3g((byte) 0);
    public final int a;
    public List b;

    public hfe(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.p(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
