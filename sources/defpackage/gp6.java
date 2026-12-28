package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class gp6 extends c4 {
    public static final Parcelable.Creator<gp6> CREATOR = new d2i((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public ep6 P;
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
    public qme y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.l(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.n);
        wwh.l(parcel, 10, this.r);
        wwh.l(parcel, 11, this.s);
        int i2 = this.w;
        wwh.q(parcel, 12, 4);
        parcel.writeInt(i2);
        wwh.p(parcel, 13, this.x);
        wwh.k(parcel, 14, this.y, i);
        wwh.p(parcel, 15, this.H);
        wwh.l(parcel, 16, this.I);
        wwh.l(parcel, 17, this.J);
        wwh.p(parcel, 18, this.K);
        boolean z = this.L;
        wwh.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.p(parcel, 20, this.M);
        wwh.p(parcel, 21, this.N);
        wwh.p(parcel, 22, this.O);
        wwh.k(parcel, 23, this.P, i);
        wwh.s(parcel, r);
    }
}
