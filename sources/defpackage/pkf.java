package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class pkf extends c4 {
    public static final Parcelable.Creator<pkf> CREATOR = new lbf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final hxe c;

    public pkf(int i, ArrayList arrayList, hxe hxeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = hxeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.p(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.s(parcel, r);
    }
}
