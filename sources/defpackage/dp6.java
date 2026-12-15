package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class dp6 extends c4 {
    public static final Parcelable.Creator<dp6> CREATOR = new uff((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public bp6 M;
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
    public y1c y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.l(parcel, 6, this.e);
        o9f.l(parcel, 7, this.f);
        o9f.l(parcel, 8, this.h);
        o9f.l(parcel, 9, this.n);
        o9f.l(parcel, 10, this.r);
        o9f.l(parcel, 11, this.s);
        int i2 = this.w;
        o9f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        o9f.p(parcel, 13, this.x);
        o9f.k(parcel, 14, this.y, i);
        o9f.p(parcel, 15, this.E);
        o9f.l(parcel, 16, this.F);
        o9f.l(parcel, 17, this.G);
        o9f.p(parcel, 18, this.H);
        boolean z = this.I;
        o9f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.p(parcel, 20, this.J);
        o9f.p(parcel, 21, this.K);
        o9f.p(parcel, 22, this.L);
        o9f.k(parcel, 23, this.M, i);
        o9f.s(parcel, r);
    }
}
