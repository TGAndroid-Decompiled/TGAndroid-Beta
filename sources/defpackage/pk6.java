package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pk6 extends c4 {
    public static final Parcelable.Creator<pk6> CREATOR = new xqe((byte) 10);
    public String a;
    public qk6 b;
    public mvb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.k(parcel, 5, this.c, i);
        u2f.s(parcel, r);
    }
}
