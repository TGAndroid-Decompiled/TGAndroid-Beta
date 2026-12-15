package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class oa8 extends c4 {
    public static final Parcelable.Creator<oa8> CREATOR = new qkd((byte) 9);
    public boolean a;
    public boolean b;
    public qe1 c;
    public boolean d;
    public rta e;
    public ArrayList f;
    public wb8 h;
    public wcc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        boolean z = this.a;
        q9f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q9f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        q9f.k(parcel, 5, this.e, i);
        q9f.h(parcel, 6, this.f);
        q9f.k(parcel, 7, this.h, i);
        q9f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        q9f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        q9f.l(parcel, 10, this.s);
        q9f.b(parcel, 11, this.w);
        q9f.s(parcel, r);
    }
}
