package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ma8 extends c4 {
    public static final Parcelable.Creator<ma8> CREATOR = new okd((byte) 9);
    public boolean a;
    public boolean b;
    public qe1 c;
    public boolean d;
    public pta e;
    public ArrayList f;
    public ub8 h;
    public ucc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        boolean z = this.a;
        o9f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o9f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        o9f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        o9f.k(parcel, 5, this.e, i);
        o9f.h(parcel, 6, this.f);
        o9f.k(parcel, 7, this.h, i);
        o9f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        o9f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        o9f.l(parcel, 10, this.s);
        o9f.b(parcel, 11, this.w);
        o9f.s(parcel, r);
    }
}
