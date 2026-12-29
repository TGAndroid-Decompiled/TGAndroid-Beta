package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bbg extends c4 {
    public static final Parcelable.Creator<bbg> CREATOR = new mfg((byte) 15);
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
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.l(parcel, 7, this.f);
        n0i.l(parcel, 8, this.h);
        n0i.l(parcel, 9, this.n);
        n0i.l(parcel, 10, this.r);
        boolean z = this.s;
        n0i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.l(parcel, 12, this.w);
        n0i.s(parcel, r);
    }
}
