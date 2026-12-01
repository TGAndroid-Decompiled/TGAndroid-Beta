package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ol6 extends c4 {
    public static final Parcelable.Creator<ol6> CREATOR = new laf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public ml6 M;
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
    public twb y;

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
        y3f.l(parcel, 11, this.s);
        int i2 = this.w;
        y3f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        y3f.p(parcel, 13, this.x);
        y3f.k(parcel, 14, this.y, i);
        y3f.p(parcel, 15, this.E);
        y3f.l(parcel, 16, this.F);
        y3f.l(parcel, 17, this.G);
        y3f.p(parcel, 18, this.H);
        boolean z = this.I;
        y3f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.p(parcel, 20, this.J);
        y3f.p(parcel, 21, this.K);
        y3f.p(parcel, 22, this.L);
        y3f.k(parcel, 23, this.M, i);
        y3f.s(parcel, r);
    }
}
