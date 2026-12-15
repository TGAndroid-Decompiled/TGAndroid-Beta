package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fkd extends c4 {
    public static final Parcelable.Creator<fkd> CREATOR = new tod((byte) 15);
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.l(parcel, 6, this.e);
        c9f.l(parcel, 7, this.f);
        c9f.l(parcel, 8, this.h);
        c9f.l(parcel, 9, this.n);
        c9f.l(parcel, 10, this.r);
        boolean z = this.s;
        c9f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.l(parcel, 12, this.w);
        c9f.s(parcel, r);
    }
}
