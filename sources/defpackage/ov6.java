package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ov6 extends c4 {
    public static final Parcelable.Creator<ov6> CREATOR = new vbh((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public mv6 P;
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
    public ovd y;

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
        g6h.l(parcel, 11, this.s);
        int i2 = this.w;
        g6h.q(parcel, 12, 4);
        parcel.writeInt(i2);
        g6h.p(parcel, 13, this.x);
        g6h.k(parcel, 14, this.y, i);
        g6h.p(parcel, 15, this.H);
        g6h.l(parcel, 16, this.I);
        g6h.l(parcel, 17, this.J);
        g6h.p(parcel, 18, this.K);
        boolean z = this.L;
        g6h.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.p(parcel, 20, this.M);
        g6h.p(parcel, 21, this.N);
        g6h.p(parcel, 22, this.O);
        g6h.k(parcel, 23, this.P, i);
        g6h.s(parcel, r);
    }
}
