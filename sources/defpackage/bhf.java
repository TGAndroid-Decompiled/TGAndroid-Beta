package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bhf extends c4 {
    public static final Parcelable.Creator<bhf> CREATOR = new klf((byte) 15);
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
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.l(parcel, 6, this.e);
        g6h.l(parcel, 7, this.f);
        g6h.l(parcel, 8, this.h);
        g6h.l(parcel, 9, this.n);
        g6h.l(parcel, 10, this.r);
        boolean z = this.s;
        g6h.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.l(parcel, 12, this.w);
        g6h.s(parcel, r);
    }
}
