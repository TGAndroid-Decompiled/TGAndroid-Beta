package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qfd extends c4 {
    public static final Parcelable.Creator<qfd> CREATOR = new grf((byte) 9);
    public String a;
    public String b;
    public zac c;
    public ruc d;
    public ruc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.k(parcel, 4, this.c, i);
        nlf.k(parcel, 5, this.d, i);
        nlf.k(parcel, 6, this.e, i);
        nlf.s(parcel, r);
    }
}
