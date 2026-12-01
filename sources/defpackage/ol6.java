package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ol6 extends c4 {
    public static final Parcelable.Creator<ol6> CREATOR = new haf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public ml6 M;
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
    public owb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.l(parcel, 5, this.d);
        u3f.l(parcel, 6, this.e);
        u3f.l(parcel, 7, this.f);
        u3f.l(parcel, 8, this.h);
        u3f.l(parcel, 9, this.n);
        u3f.l(parcel, 10, this.r);
        u3f.l(parcel, 11, this.s);
        int i2 = this.w;
        u3f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        u3f.p(parcel, 13, this.x);
        u3f.k(parcel, 14, this.y, i);
        u3f.p(parcel, 15, this.E);
        u3f.l(parcel, 16, this.F);
        u3f.l(parcel, 17, this.G);
        u3f.p(parcel, 18, this.H);
        boolean z = this.I;
        u3f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        u3f.p(parcel, 20, this.J);
        u3f.p(parcel, 21, this.K);
        u3f.p(parcel, 22, this.L);
        u3f.k(parcel, 23, this.M, i);
        u3f.s(parcel, r);
    }
}
