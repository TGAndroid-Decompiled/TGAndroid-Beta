package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class oub extends c4 {
    public static final Parcelable.Creator<oub> CREATOR = new tgd((byte) 0);
    public final int a;
    public List b;

    public oub(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.p(parcel, 2, this.b);
        o9f.s(parcel, r);
    }
}
