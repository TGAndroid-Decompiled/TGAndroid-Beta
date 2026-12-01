package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class pl6 extends c4 {
    public static final Parcelable.Creator<pl6> CREATOR = new kaf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public nl6 M;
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
    public rwb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.l(parcel, 9, this.n);
        x3f.l(parcel, 10, this.r);
        x3f.l(parcel, 11, this.s);
        int i2 = this.w;
        x3f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        x3f.p(parcel, 13, this.x);
        x3f.k(parcel, 14, this.y, i);
        x3f.p(parcel, 15, this.E);
        x3f.l(parcel, 16, this.F);
        x3f.l(parcel, 17, this.G);
        x3f.p(parcel, 18, this.H);
        boolean z = this.I;
        x3f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.p(parcel, 20, this.J);
        x3f.p(parcel, 21, this.K);
        x3f.p(parcel, 22, this.L);
        x3f.k(parcel, 23, this.M, i);
        x3f.s(parcel, r);
    }
}
