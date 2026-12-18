package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lu6 extends c4 {
    public static final Parcelable.Creator<lu6> CREATOR = new cqf((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public ju6 P;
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
    public iac y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.n);
        hkf.l(parcel, 10, this.r);
        hkf.l(parcel, 11, this.s);
        int i2 = this.w;
        hkf.q(parcel, 12, 4);
        parcel.writeInt(i2);
        hkf.p(parcel, 13, this.x);
        hkf.k(parcel, 14, this.y, i);
        hkf.p(parcel, 15, this.H);
        hkf.l(parcel, 16, this.I);
        hkf.l(parcel, 17, this.J);
        hkf.p(parcel, 18, this.K);
        boolean z = this.L;
        hkf.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.p(parcel, 20, this.M);
        hkf.p(parcel, 21, this.N);
        hkf.p(parcel, 22, this.O);
        hkf.k(parcel, 23, this.P, i);
        hkf.s(parcel, r);
    }
}
