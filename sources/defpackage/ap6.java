package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ap6 extends c4 {
    public static final Parcelable.Creator<ap6> CREATOR = new iff((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public yo6 M;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public int w;
    public ArrayList x;
    public p1c y;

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
        c9f.l(parcel, 11, this.s);
        int i2 = this.w;
        c9f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        c9f.p(parcel, 13, this.x);
        c9f.k(parcel, 14, this.y, i);
        c9f.p(parcel, 15, this.E);
        c9f.l(parcel, 16, this.F);
        c9f.l(parcel, 17, this.G);
        c9f.p(parcel, 18, this.H);
        boolean z = this.I;
        c9f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.p(parcel, 20, this.J);
        c9f.p(parcel, 21, this.K);
        c9f.p(parcel, 22, this.L);
        c9f.k(parcel, 23, this.M, i);
        c9f.s(parcel, r);
    }
}
