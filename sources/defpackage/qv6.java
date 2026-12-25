package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qv6 extends c4 {
    public static final Parcelable.Creator<qv6> CREATOR = new w8f((byte) 10);
    public String a;
    public rv6 b;
    public zac c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.k(parcel, 5, this.c, i);
        nlf.s(parcel, r);
    }
}
