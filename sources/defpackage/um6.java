package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class um6 extends c4 {
    public static final Parcelable.Creator<um6> CREATOR = new zcf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public sm6 M;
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
    public czb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.l(parcel, 6, this.e);
        q6f.l(parcel, 7, this.f);
        q6f.l(parcel, 8, this.h);
        q6f.l(parcel, 9, this.n);
        q6f.l(parcel, 10, this.r);
        q6f.l(parcel, 11, this.s);
        int i2 = this.w;
        q6f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        q6f.p(parcel, 13, this.x);
        q6f.k(parcel, 14, this.y, i);
        q6f.p(parcel, 15, this.E);
        q6f.l(parcel, 16, this.F);
        q6f.l(parcel, 17, this.G);
        q6f.p(parcel, 18, this.H);
        boolean z = this.I;
        q6f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.p(parcel, 20, this.J);
        q6f.p(parcel, 21, this.K);
        q6f.p(parcel, 22, this.L);
        q6f.k(parcel, 23, this.M, i);
        q6f.s(parcel, r);
    }
}
