package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class okd extends c4 {
    public static final Parcelable.Creator<okd> CREATOR = new dpd((byte) 15);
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
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.l(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.n);
        m9f.l(parcel, 10, this.r);
        boolean z = this.s;
        m9f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.l(parcel, 12, this.w);
        m9f.s(parcel, r);
    }
}
