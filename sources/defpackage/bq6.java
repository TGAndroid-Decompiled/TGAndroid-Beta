package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class bq6 extends c4 {
    public static final Parcelable.Creator<bq6> CREATOR = new w5i((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public zp6 P;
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
    public rpe y;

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
        n0i.l(parcel, 11, this.s);
        int i2 = this.w;
        n0i.q(parcel, 12, 4);
        parcel.writeInt(i2);
        n0i.p(parcel, 13, this.x);
        n0i.k(parcel, 14, this.y, i);
        n0i.p(parcel, 15, this.H);
        n0i.l(parcel, 16, this.I);
        n0i.l(parcel, 17, this.J);
        n0i.p(parcel, 18, this.K);
        boolean z = this.L;
        n0i.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.p(parcel, 20, this.M);
        n0i.p(parcel, 21, this.N);
        n0i.p(parcel, 22, this.O);
        n0i.k(parcel, 23, this.P, i);
        n0i.s(parcel, r);
    }
}
