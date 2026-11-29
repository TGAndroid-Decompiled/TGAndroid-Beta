package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class oyd extends c4 {
    public static final Parcelable.Creator<oyd> CREATOR = new rxd((byte) 2);
    public final int a;
    public final ArrayList b;

    public oyd(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.p(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
