package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hfd extends c4 {
    public static final Parcelable.Creator<hfd> CREATOR = new vjd((byte) 15);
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
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.l(parcel, 6, this.e);
        y3f.l(parcel, 7, this.f);
        y3f.l(parcel, 8, this.h);
        y3f.l(parcel, 9, this.n);
        y3f.l(parcel, 10, this.r);
        boolean z = this.s;
        y3f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.l(parcel, 12, this.w);
        y3f.s(parcel, r);
    }
}
