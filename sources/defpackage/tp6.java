package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tp6 extends c4 {
    public static final Parcelable.Creator<tp6> CREATOR = new ejf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public rp6 M;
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
    public n4c y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.l(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.n);
        ucf.l(parcel, 10, this.r);
        ucf.l(parcel, 11, this.s);
        int i2 = this.w;
        ucf.q(parcel, 12, 4);
        parcel.writeInt(i2);
        ucf.p(parcel, 13, this.x);
        ucf.k(parcel, 14, this.y, i);
        ucf.p(parcel, 15, this.E);
        ucf.l(parcel, 16, this.F);
        ucf.l(parcel, 17, this.G);
        ucf.p(parcel, 18, this.H);
        boolean z = this.I;
        ucf.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.p(parcel, 20, this.J);
        ucf.p(parcel, 21, this.K);
        ucf.p(parcel, 22, this.L);
        ucf.k(parcel, 23, this.M, i);
        ucf.s(parcel, r);
    }
}
