package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sf0 extends c4 {
    public static final Parcelable.Creator<sf0> CREATOR = new tbe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public rf0 f;
    public rf0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.k(parcel, 7, this.f, i);
        u6f.k(parcel, 8, this.h, i);
        u6f.s(parcel, r);
    }
}
