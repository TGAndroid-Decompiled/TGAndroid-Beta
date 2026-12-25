package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class rh8 extends c4 {
    public static final Parcelable.Creator<rh8> CREATOR = new jwd((byte) 9);
    public boolean a;
    public boolean b;
    public fg1 c;
    public boolean d;
    public y1b e;
    public ArrayList f;
    public yi8 h;
    public bmc n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        boolean z = this.a;
        nlf.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        nlf.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        nlf.k(parcel, 5, this.e, i);
        nlf.h(parcel, 6, this.f);
        nlf.k(parcel, 7, this.h, i);
        nlf.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        nlf.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        nlf.l(parcel, 10, this.s);
        nlf.b(parcel, 11, this.w);
        nlf.s(parcel, r);
    }
}
