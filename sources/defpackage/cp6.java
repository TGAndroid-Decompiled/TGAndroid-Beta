package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class cp6 extends c4 {
    public static final Parcelable.Creator<cp6> CREATOR = new sff((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public ap6 M;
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
    public w1c y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.l(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.n);
        m9f.l(parcel, 10, this.r);
        m9f.l(parcel, 11, this.s);
        int i2 = this.w;
        m9f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        m9f.p(parcel, 13, this.x);
        m9f.k(parcel, 14, this.y, i);
        m9f.p(parcel, 15, this.E);
        m9f.l(parcel, 16, this.F);
        m9f.l(parcel, 17, this.G);
        m9f.p(parcel, 18, this.H);
        boolean z = this.I;
        m9f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.p(parcel, 20, this.J);
        m9f.p(parcel, 21, this.K);
        m9f.p(parcel, 22, this.L);
        m9f.k(parcel, 23, this.M, i);
        m9f.s(parcel, r);
    }
}
