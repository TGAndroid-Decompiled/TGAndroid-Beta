package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fo6 extends c4 {
    public static final Parcelable.Creator<fo6> CREATOR = new ydf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public do6 M;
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
    public d0c y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.l(parcel, 6, this.e);
        r7f.l(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.l(parcel, 9, this.n);
        r7f.l(parcel, 10, this.r);
        r7f.l(parcel, 11, this.s);
        int i2 = this.w;
        r7f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        r7f.p(parcel, 13, this.x);
        r7f.k(parcel, 14, this.y, i);
        r7f.p(parcel, 15, this.E);
        r7f.l(parcel, 16, this.F);
        r7f.l(parcel, 17, this.G);
        r7f.p(parcel, 18, this.H);
        boolean z = this.I;
        r7f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.p(parcel, 20, this.J);
        r7f.p(parcel, 21, this.K);
        r7f.p(parcel, 22, this.L);
        r7f.k(parcel, 23, this.M, i);
        r7f.s(parcel, r);
    }
}
