package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k1d extends c4 {
    public static final Parcelable.Creator<k1d> CREATOR = new fdf((byte) 9);
    public String a;
    public String b;
    public jzb c;
    public nic d;
    public nic e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.k(parcel, 4, this.c, i);
        u6f.k(parcel, 5, this.d, i);
        u6f.k(parcel, 6, this.e, i);
        u6f.s(parcel, r);
    }
}
