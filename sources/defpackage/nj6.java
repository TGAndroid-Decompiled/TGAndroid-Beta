package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class nj6 extends c4 {
    public static final Parcelable.Creator<nj6> CREATOR = new q7f((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public lj6 M;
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
    public fub y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.l(parcel, 7, this.f);
        a1f.l(parcel, 8, this.h);
        a1f.l(parcel, 9, this.n);
        a1f.l(parcel, 10, this.r);
        a1f.l(parcel, 11, this.s);
        int i2 = this.w;
        a1f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        a1f.p(parcel, 13, this.x);
        a1f.k(parcel, 14, this.y, i);
        a1f.p(parcel, 15, this.E);
        a1f.l(parcel, 16, this.F);
        a1f.l(parcel, 17, this.G);
        a1f.p(parcel, 18, this.H);
        boolean z = this.I;
        a1f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.p(parcel, 20, this.J);
        a1f.p(parcel, 21, this.K);
        a1f.p(parcel, 22, this.L);
        a1f.k(parcel, 23, this.M, i);
        a1f.s(parcel, r);
    }
}
