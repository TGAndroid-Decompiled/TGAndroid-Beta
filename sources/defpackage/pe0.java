package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pe0 extends c4 {
    public static final Parcelable.Creator<pe0> CREATOR = new d6e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public oe0 f;
    public oe0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.k(parcel, 7, this.f, i);
        a1f.k(parcel, 8, this.h, i);
        a1f.s(parcel, r);
    }
}
