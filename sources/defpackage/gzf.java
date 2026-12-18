package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class gzf extends c4 {
    public static final Parcelable.Creator<gzf> CREATOR = new cqf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final acf c;

    public gzf(int i, ArrayList arrayList, acf acfVar) {
        this.a = i;
        this.b = arrayList;
        this.c = acfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.p(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.s(parcel, r);
    }
}
