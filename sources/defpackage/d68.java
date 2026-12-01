package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d68 extends c4 {
    public static final Parcelable.Creator<d68> CREATOR = new efd((byte) 9);
    public boolean a;
    public boolean b;
    public qd1 c;
    public boolean d;
    public epa e;
    public ArrayList f;
    public m78 h;
    public p7c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        boolean z = this.a;
        x3f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x3f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        x3f.k(parcel, 5, this.e, i);
        x3f.h(parcel, 6, this.f);
        x3f.k(parcel, 7, this.h, i);
        x3f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        x3f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        x3f.l(parcel, 10, this.s);
        x3f.b(parcel, 11, this.w);
        x3f.s(parcel, r);
    }
}
