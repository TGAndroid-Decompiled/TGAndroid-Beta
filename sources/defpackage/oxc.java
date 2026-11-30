package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oxc extends c4 {
    public static final Parcelable.Creator<oxc> CREATOR = new i9f((byte) 9);
    public String a;
    public String b;
    public mvb c;
    public pec d;
    public pec e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.k(parcel, 4, this.c, i);
        u2f.k(parcel, 5, this.d, i);
        u2f.k(parcel, 6, this.e, i);
        u2f.s(parcel, r);
    }
}
