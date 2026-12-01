package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class f68 extends c4 {
    public static final Parcelable.Creator<f68> CREATOR = new ffd((byte) 9);
    public boolean a;
    public boolean b;
    public qd1 c;
    public boolean d;
    public fpa e;
    public ArrayList f;
    public n78 h;
    public r7c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        boolean z = this.a;
        y3f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        y3f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        y3f.k(parcel, 5, this.e, i);
        y3f.h(parcel, 6, this.f);
        y3f.k(parcel, 7, this.h, i);
        y3f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        y3f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        y3f.l(parcel, 10, this.s);
        y3f.b(parcel, 11, this.w);
        y3f.s(parcel, r);
    }
}
