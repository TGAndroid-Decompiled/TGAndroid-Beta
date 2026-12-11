package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class g98 extends c4 {
    public static final Parcelable.Creator<g98> CREATOR = new jid((byte) 9);
    public boolean a;
    public boolean b;
    public me1 c;
    public boolean d;
    public csa e;
    public ArrayList f;
    public oa8 h;
    public sac n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        boolean z = this.a;
        i7f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        i7f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        i7f.k(parcel, 5, this.e, i);
        i7f.h(parcel, 6, this.f);
        i7f.k(parcel, 7, this.h, i);
        i7f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        i7f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        i7f.l(parcel, 10, this.s);
        i7f.b(parcel, 11, this.w);
        i7f.s(parcel, r);
    }
}
