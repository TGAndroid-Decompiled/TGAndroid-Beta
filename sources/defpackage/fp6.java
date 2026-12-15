package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fp6 extends c4 {
    public static final Parcelable.Creator<fp6> CREATOR = new wff((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public dp6 M;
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
    public a2c y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.l(parcel, 6, this.e);
        q9f.l(parcel, 7, this.f);
        q9f.l(parcel, 8, this.h);
        q9f.l(parcel, 9, this.n);
        q9f.l(parcel, 10, this.r);
        q9f.l(parcel, 11, this.s);
        int i2 = this.w;
        q9f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        q9f.p(parcel, 13, this.x);
        q9f.k(parcel, 14, this.y, i);
        q9f.p(parcel, 15, this.E);
        q9f.l(parcel, 16, this.F);
        q9f.l(parcel, 17, this.G);
        q9f.p(parcel, 18, this.H);
        boolean z = this.I;
        q9f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.p(parcel, 20, this.J);
        q9f.p(parcel, 21, this.K);
        q9f.p(parcel, 22, this.L);
        q9f.k(parcel, 23, this.M, i);
        q9f.s(parcel, r);
    }
}
