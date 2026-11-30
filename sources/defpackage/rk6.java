package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class rk6 extends c4 {
    public static final Parcelable.Creator<rk6> CREATOR = new i9f((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public pk6 M;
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
    public mvb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.n);
        u2f.l(parcel, 10, this.r);
        u2f.l(parcel, 11, this.s);
        int i2 = this.w;
        u2f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        u2f.p(parcel, 13, this.x);
        u2f.k(parcel, 14, this.y, i);
        u2f.p(parcel, 15, this.E);
        u2f.l(parcel, 16, this.F);
        u2f.l(parcel, 17, this.G);
        u2f.p(parcel, 18, this.H);
        boolean z = this.I;
        u2f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.p(parcel, 20, this.J);
        u2f.p(parcel, 21, this.K);
        u2f.p(parcel, 22, this.L);
        u2f.k(parcel, 23, this.M, i);
        u2f.s(parcel, r);
    }
}
