package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ghf extends c4 {
    public static final Parcelable.Creator<ghf> CREATOR = new c8f((byte) 18);
    public final int a;
    public final ArrayList b;
    public final zte c;

    public ghf(int i, ArrayList arrayList, zte zteVar) {
        this.a = i;
        this.b = arrayList;
        this.c = zteVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.p(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.s(parcel, r);
    }
}
