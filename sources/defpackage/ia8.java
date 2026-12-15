package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ia8 extends c4 {
    public static final Parcelable.Creator<ia8> CREATOR = new dkd((byte) 9);
    public boolean a;
    public boolean b;
    public qe1 c;
    public boolean d;
    public lta e;
    public ArrayList f;
    public qb8 h;
    public lcc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        boolean z = this.a;
        c9f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        c9f.k(parcel, 5, this.e, i);
        c9f.h(parcel, 6, this.f);
        c9f.k(parcel, 7, this.h, i);
        c9f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        c9f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        c9f.l(parcel, 10, this.s);
        c9f.b(parcel, 11, this.w);
        c9f.s(parcel, r);
    }
}
