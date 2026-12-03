package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nzc extends c4 {
    public static final Parcelable.Creator<nzc> CREATOR = new kbf((byte) 9);
    public String a;
    public String b;
    public lxb c;
    public qgc d;
    public qgc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.k(parcel, 4, this.c, i);
        v4f.k(parcel, 5, this.d, i);
        v4f.k(parcel, 6, this.e, i);
        v4f.s(parcel, r);
    }
}
