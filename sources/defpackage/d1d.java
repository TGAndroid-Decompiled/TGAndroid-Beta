package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d1d extends c4 {
    public static final Parcelable.Creator<d1d> CREATOR = new zcf((byte) 9);
    public String a;
    public String b;
    public czb c;
    public gic d;
    public gic e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.k(parcel, 4, this.c, i);
        q6f.k(parcel, 5, this.d, i);
        q6f.k(parcel, 6, this.e, i);
        q6f.s(parcel, r);
    }
}
