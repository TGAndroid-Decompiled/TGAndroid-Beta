package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class sv6 extends c4 {
    public static final Parcelable.Creator<sv6> CREATOR = new grf((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public qv6 P;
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
    public zac y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.l(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.n);
        nlf.l(parcel, 10, this.r);
        nlf.l(parcel, 11, this.s);
        int i2 = this.w;
        nlf.q(parcel, 12, 4);
        parcel.writeInt(i2);
        nlf.p(parcel, 13, this.x);
        nlf.k(parcel, 14, this.y, i);
        nlf.p(parcel, 15, this.H);
        nlf.l(parcel, 16, this.I);
        nlf.l(parcel, 17, this.J);
        nlf.p(parcel, 18, this.K);
        boolean z = this.L;
        nlf.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.p(parcel, 20, this.M);
        nlf.p(parcel, 21, this.N);
        nlf.p(parcel, 22, this.O);
        nlf.k(parcel, 23, this.P, i);
        nlf.s(parcel, r);
    }
}
