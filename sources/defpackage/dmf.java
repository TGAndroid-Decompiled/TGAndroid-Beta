package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class dmf extends c4 {
    public static final Parcelable.Creator<dmf> CREATOR = new zcf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final xye c;

    public dmf(int i, ArrayList arrayList, xye xyeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = xyeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.p(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.s(parcel, r);
    }
}
