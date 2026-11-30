package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pe0 extends c4 {
    public static final Parcelable.Creator<pe0> CREATOR = new w7e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public oe0 f;
    public oe0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.k(parcel, 7, this.f, i);
        u2f.k(parcel, 8, this.h, i);
        u2f.s(parcel, r);
    }
}
