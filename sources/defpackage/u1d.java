package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u1d extends c4 {
    public static final Parcelable.Creator<u1d> CREATOR = new qdf((byte) 9);
    public String a;
    public String b;
    public yzb c;
    public wic d;
    public wic e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.k(parcel, 4, this.c, i);
        i7f.k(parcel, 5, this.d, i);
        i7f.k(parcel, 6, this.e, i);
        i7f.s(parcel, r);
    }
}
