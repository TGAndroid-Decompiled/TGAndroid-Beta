package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class jm6 extends c4 {
    public static final Parcelable.Creator<jm6> CREATOR = new lbf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public hm6 M;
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
    public mxb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.l(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.n);
        w4f.l(parcel, 10, this.r);
        w4f.l(parcel, 11, this.s);
        int i2 = this.w;
        w4f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        w4f.p(parcel, 13, this.x);
        w4f.k(parcel, 14, this.y, i);
        w4f.p(parcel, 15, this.E);
        w4f.l(parcel, 16, this.F);
        w4f.l(parcel, 17, this.G);
        w4f.p(parcel, 18, this.H);
        boolean z = this.I;
        w4f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.p(parcel, 20, this.J);
        w4f.p(parcel, 21, this.K);
        w4f.p(parcel, 22, this.L);
        w4f.k(parcel, 23, this.M, i);
        w4f.s(parcel, r);
    }
}
