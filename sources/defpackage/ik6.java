package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ik6 extends c4 {
    public static final Parcelable.Creator<ik6> CREATOR = new c8f((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public gk6 M;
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
    public rub y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.l(parcel, 6, this.e);
        m1f.l(parcel, 7, this.f);
        m1f.l(parcel, 8, this.h);
        m1f.l(parcel, 9, this.n);
        m1f.l(parcel, 10, this.r);
        m1f.l(parcel, 11, this.s);
        int i2 = this.w;
        m1f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        m1f.p(parcel, 13, this.x);
        m1f.k(parcel, 14, this.y, i);
        m1f.p(parcel, 15, this.E);
        m1f.l(parcel, 16, this.F);
        m1f.l(parcel, 17, this.G);
        m1f.p(parcel, 18, this.H);
        boolean z = this.I;
        m1f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.p(parcel, 20, this.J);
        m1f.p(parcel, 21, this.K);
        m1f.p(parcel, 22, this.L);
        m1f.k(parcel, 23, this.M, i);
        m1f.s(parcel, r);
    }
}
