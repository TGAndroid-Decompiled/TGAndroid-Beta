package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class gc8 extends c4 {
    public static final Parcelable.Creator<gc8> CREATOR = new zag((byte) 9);
    public boolean a;
    public boolean b;
    public te1 c;
    public boolean d;
    public lta e;
    public ArrayList f;
    public jd8 h;
    public s0f n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        boolean z = this.a;
        n0i.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        n0i.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        n0i.k(parcel, 5, this.e, i);
        n0i.h(parcel, 6, this.f);
        n0i.k(parcel, 7, this.h, i);
        n0i.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        n0i.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        n0i.l(parcel, 10, this.s);
        n0i.b(parcel, 11, this.w);
        n0i.s(parcel, r);
    }
}
