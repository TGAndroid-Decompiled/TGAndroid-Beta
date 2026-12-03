package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class km6 extends c4 {
    public static final Parcelable.Creator<km6> CREATOR = new kbf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public im6 M;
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
    public lxb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.l(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.l(parcel, 9, this.n);
        v4f.l(parcel, 10, this.r);
        v4f.l(parcel, 11, this.s);
        int i2 = this.w;
        v4f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        v4f.p(parcel, 13, this.x);
        v4f.k(parcel, 14, this.y, i);
        v4f.p(parcel, 15, this.E);
        v4f.l(parcel, 16, this.F);
        v4f.l(parcel, 17, this.G);
        v4f.p(parcel, 18, this.H);
        boolean z = this.I;
        v4f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.p(parcel, 20, this.J);
        v4f.p(parcel, 21, this.K);
        v4f.p(parcel, 22, this.L);
        v4f.k(parcel, 23, this.M, i);
        v4f.s(parcel, r);
    }
}
