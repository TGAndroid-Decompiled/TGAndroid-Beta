package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class mub extends c4 {
    public static final Parcelable.Creator<mub> CREATOR = new rgd((byte) 0);
    public final int a;
    public List b;

    public mub(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.p(parcel, 2, this.b);
        m9f.s(parcel, r);
    }
}
