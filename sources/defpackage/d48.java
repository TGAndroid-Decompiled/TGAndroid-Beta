package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d48 extends c4 {
    public static final Parcelable.Creator<d48> CREATOR = new vcd((byte) 9);
    public boolean a;
    public boolean b;
    public de1 c;
    public boolean d;
    public zma e;
    public ArrayList f;
    public l58 h;
    public n5c n;
    public boolean r;
    public String s;
    public Bundle w;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        boolean z = this.a;
        m1f.q(parcel, 1, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.b;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m1f.k(parcel, 3, this.c, i);
        boolean z3 = this.d;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(z3 ? 1 : 0);
        m1f.k(parcel, 5, this.e, i);
        m1f.h(parcel, 6, this.f);
        m1f.k(parcel, 7, this.h, i);
        m1f.k(parcel, 8, this.n, i);
        boolean z4 = this.r;
        m1f.q(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        m1f.l(parcel, 10, this.s);
        m1f.b(parcel, 11, this.w);
        m1f.s(parcel, r);
    }
}
