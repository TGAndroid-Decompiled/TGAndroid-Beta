package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hm6 extends c4 {
    public static final Parcelable.Creator<hm6> CREATOR = new zse((byte) 10);
    public String a;
    public im6 b;
    public mxb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.k(parcel, 5, this.c, i);
        w4f.s(parcel, r);
    }
}
