package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class km6 extends e4 {
    public static final Parcelable.Creator<km6> CREATOR = new kdi((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public im6 P;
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
    public nye y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.l(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.n);
        o8i.l(parcel, 10, this.r);
        o8i.l(parcel, 11, this.s);
        int i2 = this.w;
        o8i.q(parcel, 12, 4);
        parcel.writeInt(i2);
        o8i.p(parcel, 13, this.x);
        o8i.k(parcel, 14, this.y, i);
        o8i.p(parcel, 15, this.H);
        o8i.l(parcel, 16, this.I);
        o8i.l(parcel, 17, this.J);
        o8i.p(parcel, 18, this.K);
        boolean z = this.L;
        o8i.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.p(parcel, 20, this.M);
        o8i.p(parcel, 21, this.N);
        o8i.p(parcel, 22, this.O);
        o8i.k(parcel, 23, this.P, i);
        o8i.s(parcel, r);
    }
}
