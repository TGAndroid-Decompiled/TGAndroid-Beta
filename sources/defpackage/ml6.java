package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ml6 extends c4 {
    public static final Parcelable.Creator<ml6> CREATOR = new ase((byte) 10);
    public String a;
    public nl6 b;
    public twb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.k(parcel, 5, this.c, i);
        y3f.s(parcel, r);
    }
}
