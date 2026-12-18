package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gvd extends c4 {
    public static final Parcelable.Creator<gvd> CREATOR = new pzd((byte) 15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.n);
        hkf.l(parcel, 10, this.r);
        boolean z = this.s;
        hkf.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.l(parcel, 12, this.w);
        hkf.s(parcel, r);
    }
}
