package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class eo6 extends c4 {
    public static final Parcelable.Creator<eo6> CREATOR = new qdf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public co6 M;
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
    public yzb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.l(parcel, 6, this.e);
        i7f.l(parcel, 7, this.f);
        i7f.l(parcel, 8, this.h);
        i7f.l(parcel, 9, this.n);
        i7f.l(parcel, 10, this.r);
        i7f.l(parcel, 11, this.s);
        int i2 = this.w;
        i7f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        i7f.p(parcel, 13, this.x);
        i7f.k(parcel, 14, this.y, i);
        i7f.p(parcel, 15, this.E);
        i7f.l(parcel, 16, this.F);
        i7f.l(parcel, 17, this.G);
        i7f.p(parcel, 18, this.H);
        boolean z = this.I;
        i7f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.p(parcel, 20, this.J);
        i7f.p(parcel, 21, this.K);
        i7f.p(parcel, 22, this.L);
        i7f.k(parcel, 23, this.M, i);
        i7f.s(parcel, r);
    }
}
