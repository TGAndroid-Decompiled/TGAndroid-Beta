package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dg0 extends c4 {
    public static final Parcelable.Creator<dg0> CREATOR = new xwe((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.l(parcel, 6, this.e);
        c9f.l(parcel, 7, this.f);
        c9f.l(parcel, 8, this.h);
        c9f.s(parcel, r);
    }
}
