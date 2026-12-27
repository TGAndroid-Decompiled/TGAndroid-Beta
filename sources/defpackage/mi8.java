package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mi8 extends c4 {
    public static final Parcelable.Creator<mi8> CREATOR = new zgf((byte) 9);
    public boolean a;
    public boolean b;
    public bg1 c;
    public boolean d;
    public q2b e;
    public ArrayList f;
    public vj8 h;
    public n6e n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        boolean z = this.a;
        g6h.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g6h.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        g6h.k(parcel, 5, this.e, i);
        g6h.h(parcel, 6, this.f);
        g6h.k(parcel, 7, this.h, i);
        g6h.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        g6h.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        g6h.l(parcel, 10, this.s);
        g6h.b(parcel, 11, this.w);
        g6h.s(parcel, r);
    }
}
